# API USERS

## Zero Configuracion Developer

Los siguientes pasos son un guia de como configurar manualmente keycloak para el proyecto Digital Money, sin embargo hemos
facilitado este proceso, solo debes seguir los siguientes pasos:

1. Una vez levantada la infraestructura para keycloack ingrese a localhost:8080
2. Una vez en la Consola de Administracion dirijite a en la seccion *Manage* boton *Import*
3. Clickea el boton **Select File** dirijite al archivo Backend/config/keycloak-config.json y seleccionalo
4. Asegurate de tener los siguientes valores:
    * Import users: On
    * Import clients: On
    * Import realm roles: On
    * Import client roles: On
    * If a resource exists: Overwrite
5. Click en el boton **Import**

Ahora podras trabajar en el proyecto de forma segura y funcional.

## Configuracion Inicial Keycloak

1. Una vez levantada la infraestructura para keycloack ingrese a localhost:8080
2. Debajo del logo keycloak encontrara un select con la opcion por default *Master*, de click en el select y nuevamente de click en el boton *Create Realm*

![Create Realm](../../assets/readme/create-realm.png)

3. En la casilla *Realm Name* ingrese **users** y de click en el boton *Create*
4. Dirijase a la seccion de *Manage* y clicke sobre la opción *Clients*

![Clients](../../assets/readme/clients-view.png)

5. De click sobre el boton *Create* asegurese de tener los siguientes valores:
    * Client ID: api-users
    * Client Protocol: OpenID Connect
6. De click en el boton *Save*, inmediatamente sera redirigido a la configuracion del reino donde debe asegurarse de tener los siguiente valores:
    * Client ID: api-users
    * Description: Application for management users in Digital-Money
    * Enabled: On
    * Client Protocol: OpenID Connect
    * Access Type: Confidential
    * Valid Redirect URIs: http://localhost:9090/login/oauth2/code/keycloak
    * Client authentication: On
    * Authorization: On
    * Standard flow: Checked
    * Direct access grants: Checked
    * Services accounts roles: Checked
7. Click en el boton *Save*
8. Dirijase a la pestaña de *Credentials*

![Credentials](../../assets/readme/credentials-view.png)

8. Copie el valor de *Client Secret*
9. Dirijase a la carpeta src/main/resources/application.yml y en la property **digital-money.clientSecret** remplace por su **Client Secret** copiado

### Creacion de Usuario Admin

1. Dirijase al boton *Users* en la sección *Manage*
2. Clickee el boton **Add Users**
3. Asegurese de tener los siguientes valores:
    * Username: admin
    * Email: admin@keycloak.com
    * First Name: Admin
    * Last Name: *Vacio
    * User Enabled: On
    * Email Verified: On
4. Click en *Create*
5. Una vez creado ingrese a la configuraion del usuario creado
6. Dirijase a la pestaña *Credentials*
7. Setee la contraseña **admin** para el usuario creado, asegurese de desmarcar la casilla *Temporary*
8. Dirijase a la pestaña *Role Mappings*
9. Click en el *select* *Client Roles* seleccione *realm-management*
10. Seleccione todos los disponibles en el recuadro *Available Roles* y de click en el boton *Add selected*
11. Asegurese de que ahora esos roles se encuentran el recuadro *Assigned Roles* y *Effective Roles*

### Keycloak REST API

Si necesita conocer endpoints o informacion de la api rest de keycloak dirijase a la siguiente direccion:

* http://localhost:8080/realms/users/.well-known/openid-configuration

### Configurar el Envio de Mails

Para este caso utilizaremos el servidor de correos electronicos mailhog. Especificamente mailhog corriendo en un contenedor 
docker. De este contenedor necesitaremos saber su IPAddress en la cual este corriendo el servidor. En caso de que el con
tenedor haga parte de un docker compose que a su vez tambien tiene el contenedor de keycloak, el IPAddress sera el nombre que
le fue dado al servicio de mailhog.

#### Corriendo Mailhog

Solo si necesita correr mailhog por aparte, en nuestro caso ya se encuentra en el docker compose. Puede pasar seguro a *Configuracion Mailhog y Keycloak*

1. docker run -d --name mailhog_smtp -p 1025:1025 -p 8025:8025 mailhog/mailhog
2. docker inspect mailhog_smtp
3. Esto imprimira data del container, localice la llave "IPAddress" y copie su valor lo necesitara usar mas tarde como Host en Keycloak

#### Configuracion Mailhog y Keycloak

1. En la Admin Console oprima en la esquina superior derecha sobre el usuario

![Credentials](../../assets/readme/admin-console-manage.png)

2. click sobre *Manage account*
3. Click en el boton **Personal Info**
4. Asegurese de tener los siguientes valores:
    * Username: admin
    * Email: accounts@digitalmoney.com
    * First name: Accounts
    * Last name: Digital Money
5. Click en *Save*
6. Click en la esquina superior derecha sobre **Back to security admin console**
8. Dirijase a *Realm Setting* en la seccion *Configure*
9. Dirijase a la pestaña *Email*
10. Asegurese de tener los siguientes valores:
    * Host: mailhog
    * Port: 1025
    * From Display Name: Digital Money
    * From: accounts@digitalmoney.com
    * Reply To Display Name: No Reply This Email
    * Reply To: noreply@digitalmoney.com

### Configurar mi propio Theme Keycloak

1. Dirijase a la carpeta base de keycloak
2. Si no existe cree el directorio **themes** e ingrese
3. Cree un directorio con el nombre de su theme *mytheme-theme*
4. Dentro del directorio de su theme debeb existir los siguiente archivos:
    * html.dir
    * messages.dir
    * text.dir
    * theme.properties

Para mas informacion en el siguiente tutorial: https://www.youtube.com/watch?v=0cf5NvkJhlA
