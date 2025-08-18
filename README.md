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

## Opciones Disponibles



