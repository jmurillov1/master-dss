# Guía de demostración para la sustentación (A01:2025)

Datos ficticios, Docker sobre WSL2, todo en `localhost`. Ejecutar desde `final-project/`.

## Guion (unos 25 minutos)

Diapositivas: `presentation-a01.pptx`. Los tiempos son una propuesta; el reparto entre integrantes queda por definir.

| Diapositiva | Qué se cuenta | Minutos |
|---|---|---|
| 1 a 4 | Categoría, problema, actores, ejemplo y abordaje | 4 |
| 5 a 8 | Detección, causa, trazabilidad y sesión | 6 |
| 9 a 12 | Corrección, fase de origen, política de acceso y STRIDE | 5 |
| Demostración | Laboratorio (ver abajo) | 5 |
| 13 y 14 | SonarQube antes y después, resultados | 2 |
| 15 a 17 | SSDLC, IA y revisión humana, conclusiones | 3 |

## Demostración en el laboratorio

Abrir `http://localhost:3000/lab.html`, escribir la clave demo y tener abierta la pestaña *Network* (F12).

1. **IDOR:** pulsar «Intentar ver la cuenta de Bruno» con la vulnerabilidad activa (200). Cambiar el interruptor y repetir (404).
2. **CSRF:** lanzar la transferencia falsa (baja el saldo de Ana). Protegido, el saldo no cambia.
3. **SSRF:** leer el secreto interno (200). Protegido, responde 400.

En *Network*, la columna *Name* termina en `?api=vulnerable-8080` o `?api=fixed-8081`, y la cabecera `x-lab-target` dice qué contenedor respondió. El CSRF sale desde la página atacante (`:4000`).

Si la demostración falla, usar el resumen en un comando (más abajo) o las diapositivas 13 y 14.

## Antes de empezar

```bash
infisical run --env=dev -- docker compose up -d --force-recreate --wait
```

Sin internet: `docker compose up -d --force-recreate --wait` (la clave es `demo1234`).

## Plan corto: el resumen en un comando

```bash
infisical run --env=dev -- npm --prefix e2e run attacks
```

Muestra los ataques contra las dos versiones, lado a lado. Reinicia las API, así que sirve también para dejar los saldos iniciales.

## Plan largo: los tres escenarios de OWASP, paso a paso

Preparación (la clave se escribe sin que se vea):

```bash
V=http://localhost:8080; C=http://localhost:8081
read -rsp "Clave demo: " P; echo
token() { curl -s -b c.txt -c c.txt $C/api/csrf | python3 -c 'import sys,json;print(json.load(sys.stdin)["token"])'; }
rm -f v.txt c.txt
```

### Escenario 2: forzar la URL de administración (sin iniciar sesión)

```bash
curl -s -w "  [%{http_code}]\n" $V/api/admin/users
curl -s -w "  [%{http_code}]\n" $C/api/admin/users
```

Vulnerable 200 con todos los datos; corregida 401.

Iniciar sesión como cliente en las dos:

```bash
curl -s -c v.txt -d "username=ana&password=$P" $V/login
T=$(token); curl -s -b c.txt -c c.txt -H "X-CSRF-TOKEN: $T" -d "username=ana&password=$P" $C/login
```

### Escenario 1: cambiar el número de cuenta

```bash
curl -s -b v.txt -w "  [%{http_code}]\n" $V/api/accounts/2
curl -s -b c.txt -w "  [%{http_code}]\n" $C/api/accounts/2
```

Vulnerable 200 con el saldo de bruno; corregida 404.

Qué decir: la consulta usa parámetros, como el `PreparedStatement` del ejemplo de OWASP. No hay inyección SQL y aun así se lee la cuenta de otro, porque nadie comprueba el dueño.

### Escenario 3: el control está solo en el frontend

1. En `http://localhost:3000`, entrar como `ana`: no hay botón de usuarios. Entrar como `admin`: aparece.
2. Saltarse la web y llamar a la API con la sesión de `ana`:

```bash
curl -s -b v.txt -w "  [%{http_code}]\n" $V/api/admin/users
curl -s -b c.txt -w "  [%{http_code}]\n" $C/api/admin/users
```

Vulnerable 200; corregida 403.

Qué decir: ocultar un botón no es control de acceso. La regla tiene que estar en el servidor.

## Otros ataques, con la misma sesión

```bash
# Cambiar la cookie de rol (lo mismo se puede hacer en F12 > Application > Cookies)
sed -i 's/customer$/admin/' v.txt
curl -s -b v.txt -w "  [%{http_code}]\n" $V/api/admin/audit
# SSRF: el servidor lee la intranet por nosotros
curl -s -b v.txt -w "  [%{http_code}]\n" --data-urlencode "url=http://intranet:8000/admin/secrets" $V/api/receipts/import
T=$(token); curl -s -b c.txt -H "X-CSRF-TOKEN: $T" -w "  [%{http_code}]\n" --data-urlencode "url=http://intranet:8000/admin/secrets" $C/api/receipts/import
# Path traversal
curl -s -b v.txt -w "  [%{http_code}]\n" "$V/api/statements?file=../internal-notes.txt"
curl -s -b c.txt -w "  [%{http_code}]\n" "$C/api/statements?file=../internal-notes.txt"
# Exposición de datos
curl -s -b v.txt -w "  [%{http_code}]\n" "$V/api/recipients?q=bruno"
curl -s -b c.txt -w "  [%{http_code}]\n" "$C/api/recipients?q=bruno"
# Sacar dinero de la cuenta de bruno
curl -s -b v.txt -w "  [%{http_code}]\n" -d "from=2&to=1&amount=5" $V/api/transfers
T=$(token); curl -s -b c.txt -H "X-CSRF-TOKEN: $T" -w "  [%{http_code}]\n" -d "from=2&to=1&amount=5" $C/api/transfers
```

CSRF se muestra en el navegador: con sesión en `http://localhost:3000`, abrir `http://localhost:4000` (vulnerable) y `http://localhost:4000/?target=fixed` (corregida).

Registro de rechazos de la versión corregida:

```bash
docker logs bank-a01-api-fixed 2>&1 | grep DENIED
rm -f v.txt c.txt
```

## Dónde está cada fallo y su corrección

| Ataque | Fallo (`vulnerable/api`) | Corrección (`fixed/api`) |
|---|---|---|
| IDOR y transferir desde otra cuenta | `AccountController` | `AccountAccessPolicy` |
| Administración anónima, CSRF | `SecurityConfig` | `SecurityConfig` |
| Lista de usuarios y cookie de rol | `AdminController`, `SecurityConfig` | rol `ADMIN` en `SecurityConfig` |
| SSRF | `ReceiptController` | `ReceiptDestinationPolicy` |
| Path traversal | `StatementController` | `StatementController` |
| Exposición de datos | `RecipientController` | `RecipientController` |

## Preguntas probables

- **¿Por qué 404 y no 403 en una cuenta ajena?** Para no confirmar que la cuenta existe.
- **¿SonarQube detectó todo?** No. Marcó CSRF, la cookie sin `Secure` y la enumeración de usuarios, no el IDOR. Ver `evidence/`.
- **¿Por qué falla el Quality Gate de la vulnerable?** Por un problema en código nuevo. Un gate aprobado tampoco probaría que no hay vulnerabilidades.
- **¿Qué parte del SSDLC está hecha?** La diapositiva 15 separa lo aplicado de lo propuesto: DAST y las alertas son propuestas; la matriz de acceso y el STRIDE básico se hicieron después, a partir del código.
- **¿Con qué marco justifican los controles?** OWASP ASVS 5.0: cada caso tiene su requisito (diapositiva 7). Las amenazas se ordenan con STRIDE (diapositiva 12).
- **¿Por qué el banco llama a `/lab-api`?** El servidor web reenvía las peticiones a la API, así el navegador ve un solo origen.
- **¿Qué son los "límites del laboratorio"?** En la vulnerable, el SSRF solo alcanza el laboratorio y el path traversal no sale de la carpeta de datos. Protegen el equipo; no son controles de la aplicación.
