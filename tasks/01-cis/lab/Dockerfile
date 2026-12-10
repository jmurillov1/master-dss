FROM ubuntu:20.04
RUN apt-get update && DEBIAN_FRONTEND=noninteractive apt-get install -y --no-install-recommends \
    libpam-modules libpam-runtime libpam-pwquality cracklib-runtime pamtester \
 && rm -rf /var/lib/apt/lists/*
RUN useradd -m -s /bin/bash alumno && echo 'alumno:Correcta.Clave-2026!' | chpasswd
RUN printf '@include common-auth\n@include common-account\n@include common-password\n' > /etc/pam.d/labtest
COPY *.sh /lab/
WORKDIR /lab
