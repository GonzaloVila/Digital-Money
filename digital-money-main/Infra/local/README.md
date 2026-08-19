Aquí se listan todas las variables de entorno requeridas para el entorno de **local** y que deben estar en un archivo llamado .env (a este mismo nivel).
Si no se definen tomarán por defecto los valores que se ilustran más abajo.

```
# El nombre del proyecto de compose. Los contenedores tendrán este nombre más el del servicio como prefijo, las redes y volumenes tendrán el prefijo como nombre
COMPOSE_PROJECT_NAME=digitalmoney_local
```
```
# Nombre del usuario root en la BD

MYSQL_ROOT_USER=root
```
```
# Password del usuario root en la BD

MYSQL_ROOT_PASSWORD=root
```
```
# Nombre de la base de datos a crear por primera vez

MYSQL_DATABASE=keycloak
```
```
# Puerto en que se ejecuta MySQL dentro del contenedor

MYSQL_CONTAINER_PORT=3306
```
```
# Puerto en que se expone MySQL dentro del host

MYSQL_HOST_PORT=3306
```
```
# Cuenta de usuario con acceso solo a la base de datos creada

MYSQL_USER=keycloak
```
```
# Password de la cuenta de usuario con acceso solo la base de datos creada

MYSQL_PASSWORD=password
```
```
# Nombre del usuario administrador de Keycloak

KEYCLOAK_ADMIN=admin
```
```
# Password del usuario administador de Keycloak

KEYCLOAK_ADMIN_PASSWORD=change_me
```
```
# Nombre del dominio donde está ejecutandose el servidor de keycloak

KEYCLOAK_HOSTNAME=localhost
```
```
# Puerto donde se ejecutar Keycloak en el contenedor

KEYCLOAK_CONTAINER_PORT=8080
```
```
# Puerto donde se expone Keycloak dentro del host

KEYCLOAK_HOST_PORT=8080
```
