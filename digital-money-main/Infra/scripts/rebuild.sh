#!/usr/bin/env bash

path=$1

# Carga las variables de entrono del archivo ../develop/.env
. ./export-env.sh ../${path}/.env


# Levanta Keycloak con su base de daatos, pasando las variables de entorno 
docker compose -f ../${path}/compose.yml --env-file ../${path}/.env  up -d --build --force-recreate

