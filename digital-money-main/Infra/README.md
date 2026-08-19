Para ejecutar Keycloak en diferentes ambientes se han creado unos scripts.

NOTA: Primero debes asegurarte que exista un archivo .env (No se versionará) dentro de la carpeta del ambiente a trabajar /local /develop /prod
Puedes tomar como ejemplo el .env-example que allí hay. 
Esas variables definirán los datos de acceso a Keycloak y Mysql en tu entorno.

Los datos de acceso a Keycloak en ambiente local por defecto (si se usan los mismos del .env-example) son:
```
host: localhost:8080
user: admin
password: change_me
```


Luego de crear el .env, y estando dentro de la carpeta /scripts puedes ejecutar algunos de estos comandos en la terminal:

Para levantar el ambiente en local:  
```
make local-up
```

Para bajar el ambiente en local:  
```
make local-down
```

En ambiente local si modificas el compose.yml o el Dockerfile de Keycloak, al levantar los servicios quizás no te tome los cambios realizados, en estos casos ejecutas:
```
make local-rebuild
```

Los mismos comandos aplican para los demás ambientes. Modificas [AMBIENTE] por local, develop, production
```
make [AMBIENTE]-up
make [AMBIENTE]-down
make [AMBIENTE]-rebuild
```
