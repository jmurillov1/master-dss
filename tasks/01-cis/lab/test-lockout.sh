#!/bin/bash
# Prueba funcional (argumento: valor de deny)
DENY=$1
OK='Correcta.Clave-2026!'
try() { echo "$1" | pamtester labtest alumno authenticate acct_mgmt 2>&1; echo " [rc=$?]"; }
echo "=== 1. Clave correcta antes de fallar"; try "$OK"
for i in $(seq 1 "$DENY"); do echo "=== 2. Intento fallido $i"; try mala; done
echo "=== 3. Registro de fallos"; faillock --user alumno
echo "=== 4. Clave CORRECTA con la cuenta bloqueada (debe fallar)"; try "$OK"
echo "=== 5. Desbloqueo por el administrador"; faillock --user alumno --reset; faillock --user alumno
echo "=== 6. Clave correcta después del reset (debe funcionar)"; try "$OK"
