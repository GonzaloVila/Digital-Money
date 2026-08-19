#!/usr/bin/env bash

path=$1

# Carga las variables de entrono del archivo ../develop/.env
. ./export-env.sh ../${path}/.env

# Crea redes basados en los nombres de variables de entorno
# Comentado porq dejamos la tarea de la creación dentro del compose.yml
# docker network create --driver bridge ${PRIVATE_NETWORK} &>/dev/null && echo "Creada la red ${PRIVATE_NETWORK}"   || echo "Ya existe la red ${PRIVATE_NETWORK}"
# docker network create --driver bridge ${PUBLIC_NETWORK} &>/dev/null  && echo "Creada la red ${PUBLIC_NETWORK}"   || echo "Ya existe la red ${PUBLIC_NETWORK}"

# Levanta Keycloak con su base de daatos, pasando las variables de entorno 
docker compose -f ../${path}/compose.yml --env-file ../${path}/.env  up -d

