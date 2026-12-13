# Taller 2: XML Injection bomb attacks (Coercive Parsing)

A02:2025 Security Misconfiguration + A05:2025 Injection
Ejercicio: `3.8.4_XML_Injections/Exercise_One`
Repositorio: [github.com/jmurillov1/master-dss/workshop/02-xml](https://github.com/jmurillov1/master-dss/tree/main/workshop/02-xml)

## Infografía

![Infografía resumen](infographic.png)

## 1. Introducción

El ejercicio entrega un parser XML en Java (`xmlParser.java`, con `SAXParserFactory`/`XMLReader`) sin
límites de procesamiento. Un *coercive parsing attack* le da un archivo con etiquetas anidadas a gran
profundidad y sin cerrar; el parser sigue el anidamiento hasta agotar la memoria del proceso. El enunciado
advierte que puede afectar a toda la máquina.

## 2. Preparación del ambiente

Todo se ejecuta en la terminal de la máquina virtual de VirtualBox del taller
(`security-exercises-s2021-finalcheck`), en `~/Desktop/EXERCISES/3.8.4_XML_Injections/Exercise_One`.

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

`SAXParserFactory.newInstance()` se usa con su configuración por defecto: sin procesamiento seguro y sin
límites de profundidad, de expansión de entidades ni de atributos. El parser le dedica toda la memoria
que el archivo pida.

### 3.1 Desde la perspectiva de cada actor

| Actor | Cómo percibe/encuentra la vulnerabilidad |
|---|---|
| Atacante | Le basta con que el sistema procese un XML que él controla (subida, adjunto, respuesta de otro servicio). No necesita credenciales y el archivo se genera con un bucle que imprime etiquetas de apertura. |
| Operador/desarrollador | Usó una librería estándar (`javax.xml.parsers`) asumiendo que es segura por defecto y no valida el tamaño ni la estructura antes de parsear. |
| Otros procesos del host | No deciden aceptar el archivo, pero comparten CPU y memoria con el proceso que lo analiza. |

## 4. Explotación

Prueba con un archivo válido, `books.xml`:

```
$ java xmlParser books.xml
...
endElement:"book".
endElement:"bookstore".
```

Ataque contra `largeFile.xml`, con la JVM por defecto:

```
$ java xmlParser largeFile.xml
startElement:"A0".
startElement:"A1".
startElement:"A2".
...
startElement:"A5437931".
startElement:"A5437932".
startElement:"A5437933".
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

El proceso abrió más de 5,4 millones de las 80 millones de etiquetas (el último `startElement` fue
`A5437933`) y murió con `OutOfMemoryError` al agotar el heap. La guía del taller advierte que además puede
"bloquear la computadora".

## 5. Impacto

| Actor | Impacto |
|---|---|
| Operador del servicio | El proceso del parser se cae (`OutOfMemoryError`) o deja de responder. Si atiende a varios clientes, el XML de uno puede tumbar a todos. |
| Atacante | Con un solo archivo logra una denegación de servicio, sin autenticarse ni explotar lógica de negocio. |
| Otros usuarios/procesos del host | Compiten por los mismos recursos mientras el proceso agota la memoria; según la guía, puede afectar a toda la máquina. |

Severidad: alta para disponibilidad. Construir el ataque cuesta un archivo de texto; el impacto es la caída del servicio o de la máquina.

## 6. Propiedades del software vulneradas

| Propiedad | Justificación |
|---|---|
| Disponibilidad (proceso) | Un solo archivo agota el heap del proceso Java y lo termina con `OutOfMemoryError` (§4). |
| Disponibilidad (sistema anfitrión) | La guía advierte que analizar `largeFile.xml` "puede bloquear la computadora": el consumo no queda contenido en el proceso. |

## 7. Principios de diseño incumplidos

Principios de diseño seguro de la clase (con referencia a Saltzer y Schroeder y a OWASP Secure Design Principles).

| Principio | Cómo se incumple |
|---|---|
| Seguridad por defecto | Se usan los valores por defecto de `SAXParserFactory`, sin límites de tamaño, profundidad ni complejidad. |
| Validación de datos de entrada | El archivo se procesa sin verificar su tamaño, su profundidad ni su estructura antes de consumir recursos. |
| Minimizar el área de ataque | Parser de propósito general con todo habilitado (DOCTYPE, entidades externas, anidamiento ilimitado) para una tarea que no lo necesita. |
| Defensa en profundidad | No hay una segunda barrera (timeout, límite de memoria) que contenga el daño. |

## 8. Técnicas de mitigación según marco de referencia

Marco: OWASP XML External Entity (XXE) Prevention Cheat Sheet (configuración segura de `SAXParserFactory`
y límites JAXP) y CWE-400 (Uncontrolled Resource Consumption), que recomienda acotar con un tiempo máximo
cualquier operación sobre datos no confiables.

| # | Técnica | Marco | Por qué mitiga |
|---|---|---|---|
| 1 | Límites de procesamiento JAXP fijados **antes** de crear el parser (profundidad máxima de anidamiento, expansión de entidades, tamaño total de entidades, atributos por elemento), `FEATURE_SECURE_PROCESSING`, y deshabilitar DOCTYPE/entidades externas | OWASP XXE Prevention Cheat Sheet | El parser rechaza el archivo al exceder el límite, en vez de construir millones de niveles. |
| 2 | Aislar el parsing en un hilo separado, con el hilo principal esperando un máximo de 10 segundos (`join(TIMEOUT_MS)`) | CWE-400 | Defensa en profundidad: si los límites JAXP no detienen el archivo (p. ej. un parser mal configurado en otra parte), el proceso principal recupera el control. |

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
  <img src="evidence/03-mitigation-code.png" alt="Captura 3: Mitigation/xmlParser.java abierto en VS Code, con los límites JAXP recién agregados antes de construir el parser" width="700">
  <br>
  <em>Captura 3: Mitigation/xmlParser.java abierto en VS Code, con los límites JAXP recién agregados antes de construir el parser</em>
</p>

Las propiedades `jdk.xml.*` deben fijarse **antes** de crear el `XMLReader`: Xerces las lee una sola vez al
construirse y fijarlas después no tiene efecto.

Justificación de cada valor, tomando `books.xml` como documento legítimo de referencia (profundidad 4, sin
entidades, hasta 2 atributos por elemento):

| Propiedad | Valor | Justificación |
|---|---|---|
| `jdk.xml.maxElementDepth` | 64 | Deja un margen de 16 veces sobre la profundidad de `books.xml` y corta `largeFile.xml` en el elemento 64, mucho antes de agotar el heap. |
| `jdk.xml.entityExpansionLimit` | 100 | `books.xml` no usa entidades; un tope bajo permite un uso normal y frena la expansión de entidades en cadena. |
| `jdk.xml.totalEntitySizeLimit` | 100.000 | Limita a unos 100 KB el texto que pueden generar las entidades expandidas, holgado para un documento legítimo y muy inferior a lo que consume una bomba de entidades. |
| `jdk.xml.elementAttributeLimit` | 50 | Supera con holgura los atributos por elemento de `books.xml` (dos como máximo) y evita elementos con miles de atributos. |

Con estos valores pasa `books.xml` y se rechaza `largeFile.xml`.

## 10. Pruebas de seguridad

Compilación y prueba con el archivo válido (debe funcionar igual que antes):

```
$ cd Mitigation && make
compile xmlParser.java
javac xmlParser.java

$ java xmlParser ../books.xml
[mitigacion] limites JAXP configurados (maxElementDepth=64, entityExpansionLimit=100, totalEntitySizeLimit=100000, elementAttributeLimit=50)
[mitigacion] iniciando hilo de parsing con timeout de 10000 ms
[mitigacion] parsing iniciado: ../books.xml
...
endElement:"book".
endElement:"bookstore".
[mitigacion] parsing completado: ../books.xml
[mitigacion] hilo de parsing finalizado dentro del tiempo limite
```

<p align="center">
  <img src="evidence/04-books-test-ok.png" alt="Captura 4: books.xml procesado correctamente tras la mitigacion, con las trazas [mitigacion] y sin cortes ni errores" width="700">
  <br>
  <em>Captura 4: books.xml procesado correctamente tras la mitigacion, con las trazas [mitigacion] y sin cortes ni errores</em>
</p>

Prueba con el archivo malicioso (debe rechazarse sin `OutOfMemoryError`):

```
$ java xmlParser ../largeFile.xml
[mitigacion] limites JAXP configurados (maxElementDepth=64, entityExpansionLimit=100, totalEntitySizeLimit=100000, elementAttributeLimit=50)
[mitigacion] iniciando hilo de parsing con timeout de 10000 ms
[mitigacion] parsing iniciado: ../largeFile.xml
startElement:"A0".
...
startElement:"A63".
[Fatal Error] largeFile.xml:65:5: JAXP00010006: The element "A64" has a depth of "65"
    that exceeds the limit "64" set by "jdk.xml.maxElementDepth".
[mitigacion] parsing rechazado: JAXP00010006: The element "A64" has a depth of "65" that exceeds the limit "64" set by "maxElementDepth".
[mitigacion] hilo de parsing finalizado dentro del tiempo limite
```

<p align="center">
  <img src="evidence/05-largefile-rejected.png" alt="Captura 5: largeFile.xml rechazado en el elemento 64 citando el límite configurado, sin llegar a OutOfMemoryError" width="700">
  <br>
  <em>Captura 5: largeFile.xml rechazado en el elemento 64 citando el límite configurado, sin llegar a OutOfMemoryError</em>
</p>

El archivo de 905 MB se rechaza en el elemento 64, citando el límite configurado, sin agotar el heap. Los límites JAXP cortan el ataque antes de que intervenga el timeout (técnica 2): el hilo termina "dentro del tiempo límite" en ambas pruebas.

Para comprobar que el hilo con timeout funciona de verdad y no solo que está en el código, se bajó `TIMEOUT_MS` a 1 ms de forma temporal y se corrió contra `books.xml`, un archivo legítimo que de otro modo pasa sin problema:

```
$ sed -i 's/TIMEOUT_MS = 10000/TIMEOUT_MS = 1/' xmlParser.java
$ grep -n "TIMEOUT_MS =" xmlParser.java
25:    private static final int TIMEOUT_MS = 1;
$ make
compile xmlParser.java
javac xmlParser.java

$ java xmlParser ../books.xml
[mitigacion] limites JAXP configurados (maxElementDepth=64, entityExpansionLimit=100, totalEntitySizeLimit=100000, elementAttributeLimit=50)
[mitigacion] iniciando hilo de parsing con timeout de 1 ms
[mitigacion] TIMEOUT: el parsing supero 1 ms, se aborta el proceso (posible archivo malicioso).
```

<p align="center">
  <img src="evidence/06-timeout-triggered.png" alt="Captura 6: timeout forzado a 1 ms, el hilo aborta el parsing de books.xml antes de completarlo" width="700">
  <br>
  <em>Captura 6: timeout forzado a 1 ms, el hilo aborta el parsing de books.xml antes de completarlo</em>
</p>

Con el timeout en 1 ms, el proceso principal recupera el control antes de que el hilo termine de parsear incluso un archivo válido, confirmando que la segunda barrera (técnica 2) sí se activa cuando el tiempo se agota. Después se revirtió `TIMEOUT_MS` a 10000 y se recompiló, confirmando que `books.xml` vuelve a procesarse completo.

## 11. Conclusiones y recomendaciones

El parser vulnerable dedicaba recursos sin límite a cualquier XML, por lo que un archivo de texto trivial
provocó la denegación de servicio del proceso y, según la guía, potencialmente de la máquina. La causa es
una configuración insegura por omisión: `SAXParserFactory.newInstance()` no impone límites si no se piden.

La corrección combina límites JAXP fijados antes de construir el parser, que cortan el ataque al
excederlos, y un hilo con timeout de 10 segundos como respaldo, verificado forzándolo a 1 ms contra un
archivo legítimo (§10, Captura 6). Se recomienda aplicar límites explícitos y
timeout a cualquier parser de datos no confiables (XML, JSON u otro), sin asumir que el valor por defecto de
la librería es seguro.
