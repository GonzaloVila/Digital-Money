Para ejecutar este compose debes ejecutar el siguiente comando desde este mismo path

```
docker compose up -d --build --force-recreate
```

Esto generará una imagen de cada microservicio. Compilará (optiomizado con cache para reducir el tiempo de build) el código fuente que haya en el momento de ejecutarlo (de todos los microservicios), así que siempre levantará la versión más actualziada del proyecto en local.

El compose expone también todos los puertos de los servicios en la máquina localhost, para que puedan acceder a probar si algo no anda bien, pero lo hace en el mismo puerto más 10000. Es decir si el puerto del contenedot de eureka-server es 8761, en el localhost lo expondrá en 18761, y lo mismo para los demás servicios.

Todos los microservicios están dentro de la misma red de docker y se podrán comunicar unos con otros mediante el nombre del servicio que se configuró en el compose.yml (y los respectivos puertos abiertos de cada servicio)

```
http://api-accounts:[PORT]
http://api-users:[PORT]
http://api-cards:[PORT]
http://config-server:[PORT]
http://eureka-server:[PORT]
http://mysql-server:[PORT]
```



