#!/bin/bash
# Segunda recomendación: calidad e historial de contraseñas
cat >> /etc/security/pwquality.conf <<CONF
minlen = 14
minclass = 4
difok = 2
maxrepeat = 3
maxsequence = 3
dictcheck = 1
enforcing = 1
enforce_for_root
CONF
printf 'Name: pwhistory password history checking\nDefault: yes\nPriority: 1023\nPassword-Type: Primary\nPassword:\n\trequisite\tpam_pwhistory.so remember=24 enforce_for_root use_authtok\n' > /usr/share/pam-configs/pwhistory
DEBIAN_FRONTEND=noninteractive pam-auth-update --enable pwhistory
echo "--- common-password"; grep -v '^#' /etc/pam.d/common-password | sed '/^$/d'
change() { echo "=== $1"; printf '%s\n%s\n' "$2" "$2" | pamtester labtest alumno chauthtok 2>&1; echo " [rc=$?]"; }
change "Clave débil (debe rechazarse)" 'abc123'
change "Clave robusta (debe aceptarse)" 'Nueva.Frase-Larga#84'
change "Segunda clave robusta (debe aceptarse)" 'Otra.Montana-Verde#57'
change "Reutilizar la anterior (debe rechazarse)" 'Nueva.Frase-Larga#84'
