#!/usr/bin/env bash

path=$1

# Carga las variables de entrono del archivo ../develop/.env
. ./export-env.sh ../${path}/.env

# Baja los servicios del compose, pasando las variables de entorno de dos ficheros distintos
docker compose -f ../${path}/compose.yml --env-file ../${path}/.env  down
