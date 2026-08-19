# Exporta el reino de users desde el contenedor  digitalmoney_local-keycloak-1  y lo guarda en el disco bajo Backend

path=$1
realm=$2

# lo exporta al /opt/keycloak
docker exec digitalmoney_${path}-keycloak-1 ./bin/kc.sh export --users realm_file --file ${realm}.json --realm ${realm}

# copiarlo a local
docker cp digitalmoney_${path}-keycloak-1:/opt/keycloak/${realm}.json ../../Backend/config/keycloak/realms/${path}