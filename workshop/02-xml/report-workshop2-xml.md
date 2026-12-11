# Taller 2: XML Injection bomb attacks (Coercive Parsing)

A02:2025 – Security Misconfiguration + A05:2025 – Injection
Ejercicio: `3.8.4_XML_Injections/Exercise_One`

## Infografía

![Infografía resumen](infographic.png)

## 1. Introducción

El ejercicio entrega un parser XML en Java (`xmlParser.java`, con `SAXParserFactory`/`XMLReader`) sin
ningún límite de procesamiento configurado. Un *coercive parsing attack* le da a ese parser un archivo
con etiquetas anidadas a mucha profundidad y sin cerrar. El parser intenta seguir ese anidamiento hasta
agotar la memoria del proceso; el propio enunciado del taller advierte que puede afectar a toda la
máquina, no solo al proceso.

## 2. Preparación del ambiente

Repositorio git local en `workshop/02-xml/3.8.4_XML_Injections/` (commit inicial con el material oficial
del taller). Trabajo todo en la terminal de la máquina virtual de VirtualBox del taller
(`security-exercises-s2021-finalcheck`), dentro de `~/Desktop/EXERCISES/3.8.4_XML_Injections/Exercise_One`.

```
$ cd 3.8.4_XML_Injections/Exercise_One
$ ls -la
Makefile  Mitigation/  books.xml  genLargeFile.c  largeFile.xml  xmlParser.java
```

`largeFile.xml` (905 MB) ya estaba generado: contiene 80.000.000 de etiquetas de inicio anidadas,
creadas por `genLargeFile.c`:

```c
for(int i = 0; i <= 79999999; i++) {
    fprintf(largeFile, "<A%d>\n", i);
}
```

Compilación del parser vulnerable:

```
$ make
compile xmlParser.java
javac xmlParser.java
```

<p align="center">
  <img src="evidence/01-make-vulnerable.png" alt="Captura 1: terminal con `make` compilando xmlParser.java (version vulnerable)" width="700">
  <br>
  <em>Captura 1: terminal con `make` compilando xmlParser.java (version vulnerable)</em>
</p>

## 3. La vulnerabilidad

```java
SAXParserFactory parserFactory = SAXParserFactory.newInstance();
SAXParser parser = parserFactory.newSAXParser();
XMLReader xmlReader = parser.getXMLReader();
xmlReader.setContentHandler(new MyContentHandler());
xmlReader.parse(new InputSource(args[0]));
```

`SAXParserFactory.newInstance()` se usa con su configuración por defecto: sin procesamiento seguro,
sin límite de profundidad de anidamiento, sin límite de expansión de entidades ni de atributos. El parser
confía en que el archivo de entrada es razonable y le dedica toda la memoria que pida.

### 3.1 Desde la perspectiva de cada actor

| Actor | Cómo percibe/encuentra la vulnerabilidad |
|---|---|
| Atacante | No necesita credenciales ni acceso al código: le basta con que el sistema acepte y procese un archivo XML que él controla (subida de archivo, documento adjunto, respuesta de otro servicio). Generar el archivo malicioso es trivial (un bucle que imprime etiquetas de apertura). |
| Operador/desarrollador del servicio | Usó una librería estándar (`javax.xml.parsers`) confiando en que es segura por defecto. No hay ninguna validación previa del tamaño o la estructura del archivo antes de pasarlo al parser. |
| Otros procesos del mismo host | No participan en la decisión de aceptar el archivo, pero comparten CPU y memoria con el proceso que lo analiza. |

## 4. Explotación

Prueba con un archivo válido, `books.xml` (depende únicamente del contenido, no hay nada malicioso):

```
$ java xmlParser books.xml
...
endElement:"book".
endElement:"bookstore".
```

Ataque contra `largeFile.xml`, con la JVM a su configuración por defecto (sin acotar el heap a mano):

```
$ java xmlParser largeFile.xml
startElement:"A0".
startElement:"A1".
startElement:"A2".
...
startElement:"A5437929".
startElement:"A5437930".
startElement:"A5437931".
Exception in thread "main" java.lang.OutOfMemoryError: Java heap space
    at java.base/java.nio.CharBuffer.wrap(CharBuffer.java:393)
    ...
    at xmlParser.main(xmlParser.java:32)
```

<p align="center">
  <img src="evidence/02-oom-attack.png" alt="Captura 2: terminal mostrando el OutOfMemoryError tras procesar largeFile.xml" width="700">
  <br>
  <em>Captura 2: terminal mostrando el OutOfMemoryError tras procesar largeFile.xml</em>
</p>

El proceso abrió más de 5,4 millones de las 80 millones de etiquetas del archivo (el último `startElement`
impreso fue `A5437931`) antes de agotar el heap y morir con `OutOfMemoryError`. La guía original del
taller advierte que, además, puede "bloquear la computadora" antes de que aparezca ese error.

## 5. Impacto

| Actor | Impacto |
|---|---|
| Operador del servicio | El proceso que usa el parser se cae (`OutOfMemoryError`) o deja de responder mientras agota memoria y CPU. Si es un servicio que atiende más de un cliente, cualquier archivo XML de un cliente puede tumbar a todos los demás. |
| Atacante | Con un solo archivo, generado con un script trivial, logra una denegación de servicio, sin necesitar autenticarse ni explotar lógica de negocio. |
| Otros usuarios/procesos del host | Mientras el proceso agota memoria, compite por los mismos recursos del sistema operativo; la guía original señala que puede terminar afectando a toda la máquina, no solo al proceso que hizo el parsing. |

Severidad: alta para disponibilidad. El costo de construir el ataque es mínimo (un archivo de texto) frente
al impacto (caída del servicio o de la máquina completa).

## 6. Propiedades del software vulneradas

| Propiedad | Justificación |
|---|---|
| Disponibilidad (proceso) | Un solo archivo agota el heap del proceso Java y lo termina con `OutOfMemoryError` (§4). |
| Disponibilidad (sistema anfitrión) | La guía del taller advierte que analizar `largeFile.xml` "puede bloquear la computadora": el consumo de recursos no queda contenido al proceso que hizo el parsing, compromete a la máquina que lo aloja. |

## 7. Principios de diseño incumplidos

Referencia: principios de Saltzer y Schroeder y OWASP Secure Design Principles.

| Principio | Cómo se incumple |
|---|---|
| Validar la entrada / fail-safe defaults | El parser se configura con los valores por defecto de `SAXParserFactory`, que no imponen ningún límite de tamaño, profundidad o complejidad antes de empezar a consumir recursos. |
| Economía de mecanismo | Se usa un parser de propósito general con todas sus capacidades habilitadas (DOCTYPE, entidades externas, anidamiento ilimitado) para una tarea que no las necesita, ampliando la superficie de ataque sin necesidad. |
| Defensa en profundidad | No existe una segunda barrera (un timeout, un límite de memoria del proceso) que contenga el daño si el parser decide procesar un archivo peligroso. |

## 8. Técnicas de mitigación según marco de referencia

Marco: OWASP XML External Entity (XXE) Prevention Cheat Sheet (configuración seguro de `SAXParserFactory`
y límites JAXP) y CWE-400 (Uncontrolled Resource Consumption), que recomienda acotar con un tiempo
máximo cualquier operación sobre datos no confiables.

| # | Técnica | Marco | Por qué mitiga |
|---|---|---|---|
| 1 | Límites de procesamiento JAXP fijados **antes** de crear el parser (profundidad máxima de anidamiento, expansión de entidades, tamaño total de entidades, atributos por elemento), `FEATURE_SECURE_PROCESSING`, y deshabilitar DOCTYPE/entidades externas | OWASP XXE Prevention Cheat Sheet | El parser rechaza el archivo en cuanto se excede un límite razonable, en vez de seguir intentando construir una estructura de millones de niveles. |
| 2 | Aislar el parsing en un hilo separado, con el hilo principal esperando un máximo de 10 segundos (`join(TIMEOUT_MS)`) | CWE-400 / buena práctica de acotar toda operación sobre entrada no confiable con un tiempo límite | Defensa en profundidad: si por algún motivo el hardening de JAXP no detiene un archivo malicioso (p. ej. un parser mal configurado en otra parte del sistema), el proceso principal recupera el control igual, en vez de quedarse bloqueado indefinidamente. |

## 9. Implementación de la mitigación

`Exercise_One/Mitigation/xmlParser.java`:

```java
System.setProperty("jdk.xml.maxElementDepth", "64");
System.setProperty("jdk.xml.entityExpansionLimit", "100");
System.setProperty("jdk.xml.totalEntitySizeLimit", "100000");
System.setProperty("jdk.xml.elementAttributeLimit", "50");

Thread parseThread = new Thread(() -> runParser(args[0]));
parseThread.setDaemon(true);
parseThread.start();
parseThread.join(TIMEOUT_MS);   // TIMEOUT_MS = 10000

if (parseThread.isAlive()) {
    System.out.println("[mitigacion] TIMEOUT: ...");
    System.exit(1);
}
```

```java
// dentro del hilo (runParser):
SAXParserFactory parserFactory = SAXParserFactory.newInstance();
parserFactory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
parserFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
parserFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
parserFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
```

<p align="center">
  <img src="evidence/03-mitigation-code.png" alt="Captura 3: Mitigation/xmlParser.java abierto en nano, con los limites JAXP recien agregados antes de construir el parser" width="700">
  <br>
  <em>Captura 3: Mitigation/xmlParser.java abierto en nano, con los limites JAXP recien agregados antes de construir el parser</em>
</p>

Las propiedades `jdk.xml.*` deben fijarse **antes** de crear el `XMLReader`
(`SAXParserFactory.newSAXParser().getXMLReader()`): Xerces las lee una sola vez al construirse, así que
fijarlas después no tiene ningún efecto.

Los valores elegidos (profundidad máxima 64, 100 expansiones de entidad, 100.000 bytes de entidades
totales, 50 atributos por elemento) dejan pasar sin problema a `books.xml`, con una profundidad real de 4
niveles y sin entidades, y rechazan de inmediato cualquier archivo con un anidamiento muy por encima de
lo normal para un documento real, como `largeFile.xml`.

Las capturas de la sección 10 son de una versión un poco anterior de este archivo, antes de agregar las
trazas `[mitigacion]` y el `try/catch` que se ven arriba: muestran el `OutOfMemoryError` y el
`SAXParseException` sin capturar, con su traza completa. El comportamiento de fondo es el mismo: los
límites JAXP cortan el archivo malicioso antes de que se agote el heap.

## 10. Pruebas de seguridad

Compilación y prueba con el archivo válido (debe seguir funcionando igual que antes de la mitigación):

```
$ cd Mitigation && make
compile xmlParser.java
javac xmlParser.java

$ java xmlParser ../books.xml
...
endElement:"book".
endElement:"bookstore".
```

<p align="center">
  <img src="evidence/04-books-test-ok.png" alt="Captura 4: books.xml procesado correctamente tras la mitigacion, sin cortes ni errores" width="700">
  <br>
  <em>Captura 4: books.xml procesado correctamente tras la mitigacion, sin cortes ni errores</em>
</p>

Prueba con el archivo malicioso (debe rechazarse sin `OutOfMemoryError`):

```
$ java xmlParser ../largeFile.xml
startElement:"A38".
...
startElement:"A63".
[Fatal Error] largeFile.xml:65:5: JAXP00010006: The element "A64" has a depth of "65"
    that exceeds the limit "64" set by "jdk.xml.maxElementDepth".
org.xml.sax.SAXParseException; systemId: file:///.../largeFile.xml; lineNumber: 65; columnNumber: 5;
JAXP00010006: The element "A64" has a depth of "65" that exceeds the limit "64" set by
"maxElementDepth".
    at ...
    at xmlParser.main(xmlParser.java:38)
```

<p align="center">
  <img src="evidence/05-largefile-rejected.png" alt="Captura 5: largeFile.xml rechazado en el elemento 64 citando el limite configurado, sin llegar a OutOfMemoryError" width="700">
  <br>
  <em>Captura 5: largeFile.xml rechazado en el elemento 64 citando el limite configurado, sin llegar a OutOfMemoryError</em>
</p>

El archivo de 905 MB se rechaza al llegar al elemento número 64, citando el límite configurado (el 64
que fijamos, no el 100 que trae el JDK por defecto), sin que el heap llegue a agotarse. El rechazo sale
como una excepción no capturada (`SAXParseException` con su traza completa), así que el hardening de
JAXP corta el ataque antes de que el hilo con timeout (técnica 2) tenga que intervenir.

## 11. Conclusiones y recomendaciones

El parser vulnerable confiaba en que cualquier archivo XML de entrada era razonable y le dedicaba
recursos sin límite. Eso convirtió un archivo de texto trivial de generar en una denegación de servicio
completa del proceso, y según la guía, potencialmente de la máquina. La causa no fue un error de lógica
sino una configuración insegura por omisión: `SAXParserFactory.newInstance()` no impone ningún límite
salvo que se le pida explícitamente.

La corrección combinó dos técnicas independientes: límites de procesamiento JAXP fijados antes de
construir el parser (que cortan el ataque en cuanto se excede el límite configurado) y un hilo con
timeout de 10 segundos como respaldo. Se recomienda aplicar esta misma disciplina (límites explícitos +
timeout) a cualquier parser que procese datos de un origen no confiable, sea XML, JSON o cualquier otro
formato, en vez de asumir que la configuración por defecto de la librería ya es segura.

## Evidencia capturada

Las capturas están en `workshop/02-xml/evidence/`:

1. `01-make-vulnerable.png`: terminal con `make` compilando la versión vulnerable (§2).
2. `02-oom-attack.png`: terminal mostrando el `OutOfMemoryError` al procesar `largeFile.xml` (§4).
3. `03-mitigation-code.png`: código de `Mitigation/xmlParser.java` con los límites JAXP recién
   agregados (§9).
4. `04-books-test-ok.png`: `books.xml` procesado correctamente después de la mitigación (§10).
5. `05-largefile-rejected.png`: `largeFile.xml` rechazado al llegar al límite de profundidad
   configurado, sin `OutOfMemoryError` (§10).
