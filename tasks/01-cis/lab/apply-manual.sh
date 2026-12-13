#!/bin/bash
# Método alternativo: edición manual de common-auth y common-account con pam_faillock
set -e
cp -n /etc/pam.d/common-auth /etc/pam.d/common-auth.bak
cp -n /etc/pam.d/common-account /etc/pam.d/common-account.bak
/lab/faillock-conf.sh 4 600
sed -i '/^auth.*pam_unix\.so/i auth    required                        pam_faillock.so preauth' /etc/pam.d/common-auth
sed -i '/^auth.*pam_unix\.so/a auth    [default=die]                   pam_faillock.so authfail\nauth    sufficient                      pam_faillock.so authsucc' /etc/pam.d/common-auth
sed -i '/^account.*pam_unix\.so/i account required                        pam_faillock.so' /etc/pam.d/common-account
