#!/bin/bash
# Auditoría: estado de la configuración de bloqueo
echo "--- pam_faillock en common-auth / common-account"
grep -n 'pam_faillock' /etc/pam.d/common-auth /etc/pam.d/common-account || echo "NO CONFIGURADO"
echo "--- parámetros activos en faillock.conf"
grep -E '^\s*(deny|unlock_time|fail_interval|even_deny_root|root_unlock_time)' /etc/security/faillock.conf || echo "SIN PARAMETROS"
