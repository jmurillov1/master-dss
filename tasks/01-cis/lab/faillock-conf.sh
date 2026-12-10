#!/bin/bash
# Parámetros del bloqueo (argumentos: deny unlock_time)
set -e
cp -n /etc/security/faillock.conf /etc/security/faillock.conf.bak
cat >> /etc/security/faillock.conf <<CONF
deny = $1
unlock_time = $2
fail_interval = 900
even_deny_root
root_unlock_time = 60
CONF
