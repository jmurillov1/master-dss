#!/bin/bash
# Comprobaciones basadas en las auditorías CIS Ubuntu 20.04 v3.0.0
ok() { if eval "$2" >/dev/null 2>&1; then echo "PASS  $1"; else echo "FAIL  $1"; fi; }
F=/etc/security/faillock.conf
ok "5.3.2.2   faillock activo (preauth, authfail, account)" "grep -Pq 'pam_faillock\.so\h+preauth' /etc/pam.d/common-auth && grep -Pq 'pam_faillock\.so\h+authfail' /etc/pam.d/common-auth && grep -q pam_faillock /etc/pam.d/common-account"
ok "5.3.3.1.1 deny entre 1 y 5" "grep -Pi '^\h*deny\h*=\h*[1-5]\b' $F"
ok "5.3.3.1.2 unlock_time 0 o >= 900" "grep -Pi '^\h*unlock_time\h*=\h*(0|9[0-9][0-9]|[1-9][0-9]{3,})\b' $F"
ok "5.3.3.1.3 root incluido" "grep -Pi '^\h*(even_deny_root|root_unlock_time\h*=\h*\d+)\b' $F && ! grep -Pi '^\h*root_unlock_time\h*=\h*([1-9]|[1-5][0-9])\b' $F"
