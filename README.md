<h1 align="center">ForoHub</h1>

<p align="center">Esta es una aplicación es un API REST usando Java Spring Boot.  La aplicación se diseño para su uso en un foro.  Un foro es un lugar donde todos los participantes de una plataforma pueden colocar sus preguntas sobre determinados asuntos. En ForoHub los estudiantes utilizan el foro para resolver sus dudas sobre los cursos y proyectos en los que están participando.  Tiene capacidad para registro de usuarios, autentificación y de autorización de login por medio de token JWT, para que solo usuario autentificados puedan acceder a la información o publicar en el mismo.</p>

<h3 align="center">Diagrama de la Base de Datos</h3>

<p align="center"><img width="477" height="511" alt="Image" src="https://github.com/user-attachments/assets/ae077db4-421b-423a-9ec6-994eca3e1bfe" /></p>

<hr>

![Static Badge](https://img.shields.io/badge/lenguaje_de_programación-Java-blue)
![Static Badge](https://img.shields.io/badge/version_de_JKD-21-yellow)
![Static Badge](https://img.shields.io/badge/version_de_MySQL-8.0.42-blue)
![Static Badge](https://img.shields.io/badge/version_de_SpringBoot-3.5.4-yellow)
![Static Badge](https://img.shields.io/badge/version_de_SpringdocOpenapi-1.8.0-blue)

## Instalación y ejecución.

1.   **Clonar el repositorio**
   
Para hacer esto, ir al repositorio y copiar el link http

```
https://github.com/alexedwin1/literalura.git

```

También se puede descargar el archivo zip y descomprimir la carpeta en el escritorio o en algun directorio específico.

Abrir Git Bash y usar el siguiente comando seguido del link de arriba
```
git clone <link>
```

2.   **Uso de un IDE como IntelliJ**

  Abrir la carpeta clonada o extraída del zip con IntelliJ u otro IDE (el código se creo usando IntelliJ)
  
3.   **Gestor de Base de Datos MySQL**
   
  Antes de ejecutar la aplicación se debe crear una base de datos con nombre `forohub` con MySQL Workbench
- [Link descarga MySQL Workbench](https://dev.mysql.com/downloads/workbench/).


4.  **Configurar conexión a la base de datos**
- Una vez dentro de IntelliJ y abierto el proyecto en `src | main | Resources`, abrir `application.propierties` y revisar que este configurado de esta forma:
  
```
spring.datasource.url=jdbc:mysql://localhost/foro_hub
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
```

  `DB_USER` y `DB_PASSWORD` son variables de entorno que tienen que ser configurado en la maquina en la cual será ejecutado la aplicación.  Tambien se puede sustituir `${DB_USER}` y `${DB_PASSWORD}` por el usuario y la contraseña de MySQL, creados cuando se instaló.
- Guardar.
- Todas las dependencias están en el archivo pom.xml, es probable que sea necesario actualizar o recargar estas dependencias presionando el botón `Maven` en la barra lateral derecha y luego presionando `Sync/Reload All Maven Projects`.

6. **Ejecución de la aplicación**
Para ejecutar la aplicación abrimos `ForohubApplication.java`, el cuál da la opción de `Run`.  Esta se encuentra en `forohub | src | main | java`

---

## Probar funcionamiento

Para probar el funcionamiento de la API REST proporcionamos este link, que ofrece interfaz web interactiva (Swagger UI) que permite visualizar la documentación de la API y probar los endpoints directamente desde el navegador.

[Link Swagger-UI con endpoints de la API REST](http://localhost:8080/swagger-ui/index.html).

### Opciones Disponibles

> 1. Todas las funciones de Tópico están disponibles para que puedan ser usados una vez se está autenticado y autorizado.
> 2. Las funciones Usuario, Perfil y Curso solo se muestran como parte del proyecto pero no estan totalmente funcionales. Es necesario ingresarlos de forma manual en la base de datos antes de usar autentificacion-controller.  Para que funcione, en contrasena del usuario se debe almacenar la contraseña con hash Bcrypt, no en texto plano. Para esto se puede usar este link para generar el hash de la contraseña [Generar hash Bcrypt de contraseñas](https://bcrypt-generator.com/).
> 3. autenticacion-controller es el único al que se tiene acceso sin que pida autentificación ni autorización para ingresar.  Al tener ya un usuario registrado, ya puede realizar login y pedir un token JWT para poder tener acceso a las funciones de Tópico.

### Interfaz Swagger-UI

Una vez dentro de la interfaz interactiva de Swagger-UI, se muestran los siguientes endpoints

<img width="1288" height="609" alt="Image" src="https://github.com/user-attachments/assets/404fe502-49ce-4453-ad3a-51f7e3cbb6d0" />
<img width="1291" height="543" alt="Image" src="https://github.com/user-attachments/assets/3ee15f3d-732f-438c-af14-5e6b9ac85064" />
<img width="1285" height="589" alt="Image" src="https://github.com/user-attachments/assets/494cd74a-2044-4985-90fb-8ee3bc7025e0" />

### Login con autenticación y autorización

Ir a `autentication-controller`, presionar `POST` y luego `Try it out` e ingresar los datos del usuario previamente registrado en la base de datos. Aquí si se coloca la contraseaña del usuario en texto plano (en la base de datos la contraseña ya esta almacenada con hash Bcrypt y alli se realiza la comparación).

```
{
  "login": "edwin.anona@example.com",
  "contrasena": "123456"
}
```

Devolverá un token, copiar y pegar en `Authorize` y aceptar.  Esto se encuentra en la parte superior derecha.  Se habilitaran las funciones disponibles por estar ya autenticado y autorizado.  **Recordar que las funciones de Tópico son las que estan disponibles de momento**

### Crear un tópico

Ir a `topico-controller`, presionar `POST/topicos` y luego `Try it out`, en `Request body` enviar un `json`como el del ejemplo y presionar Execute.  Crear otros para poder listarlos después.

```
{
  "titulo": "Mejor forma de aprender Spring Boot",
  "mensaje": "¿Qué recursos recomiendan para mejorar en Spring Boot?",
  "autorId": 2,
  "cursoId": 2
}
```

### Listar tópicos
Ir a `topico-controller`, presionar `GET/topicos` y luego `Try it out`, en `Parameters` enviar lo siguiente y presionar Execute.  Devolverá la lista de tópicos que existan.

```
{
}
```

### Detallar un tópico por ID
Ir a `topico-controller`, presionar `GET/topicos/{id}` y luego `Try it out`, en `Parameters` ingresar el ID y presionar Execute. Devolverá el tópico con ese ID.

### Actualizar un tópico
Ir a `topico-controller`, presionar `PUT/topicos/{id}` y luego `Try it out`, en `Parameters` ingresar el ID y los datos `json` como los del ejemplo y presionar Execute. Actualizará los datos enviados.

```
{
  "titulo": "Error al iniciar aplicación",
  "mensaje": "Al ejecutar la app me da un error de conexión a la base de datos.",
  "autorId": 1,
  "cursoId": 1
}
```

### Eliminar un tópico

Ir a `topico-controller`, presionar `DELETE/topicos/{id}` y luego `Try it out`, en `Parameters` ingresar el ID y presionar Execute. Eliminará el tópico de forma lógica, es decir físicamente seguirá existiendo en la base de datos por cuestiones de auditoría u otros.  Ya no será visible para los demás en el foro.

---

### Salir

Presionar `Authorize` y `Logout`.

---

```
Release date: 17-August-2025
```
---








