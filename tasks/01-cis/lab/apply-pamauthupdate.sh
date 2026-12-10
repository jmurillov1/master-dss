#!/bin/bash
# Variante v3.0.0: perfiles de pam-auth-update
set -e
/lab/faillock-conf.sh 5 900
printf 'Name: Enable pam_faillock to deny access\nDefault: yes\nPriority: 0\nAuth-Type: Primary\nAuth:\n\t[default=die]\tpam_faillock.so authfail\n' > /usr/share/pam-configs/faillock
printf 'Name: Notify of failed login attempts and reset count upon success\nDefault: yes\nPriority: 1024\nAuth-Type: Primary\nAuth:\n\trequisite\tpam_faillock.so preauth\nAccount-Type: Primary\nAccount:\n\trequired\tpam_faillock.so\n' > /usr/share/pam-configs/faillock_notify
DEBIAN_FRONTEND=noninteractive pam-auth-update --enable faillock
DEBIAN_FRONTEND=noninteractive pam-auth-update --enable faillock_notify
