# Gestión de contactos

Aplicación web con Java 17, servlets, JSP, JSTL y JDBC. Incluye crear, listar, editar y eliminar contactos.

## Preparación

1. Instala Java 17, MySQL y Tomcat 10.1.
2. Ejecuta `database/script.sql` en MySQL. Crea la base `personas` y la tabla `persona`. Puedes repetirlo sin borrar registros.
3. Configura estas variables de entorno para el proceso de Tomcat si tus credenciales son distintas de `root` con contraseña vacía.

   - `DB_USER` con el usuario de MySQL.
   - `DB_PASSWORD` con su contraseña.
   - `DB_URL` si MySQL usa otro host o puerto. Ejemplo `jdbc:mysql://localhost:3306/personas?useSSL=false&serverTimezone=UTC`.

4. Abre el `pom.xml` como proyecto Maven en IntelliJ y selecciona JDK 17. También puedes ejecutar `mvnw.cmd package` en Windows.
5. Copia `target/JDBC-1.0-SNAPSHOT.war` en `webapps` de Tomcat y abre `http://localhost:8080/JDBC-1.0-SNAPSHOT/`.

Si usabas la versión anterior del proyecto con una base llamada `jdbc`, sus datos permanecen allí. El nuevo script no los elimina ni los copia a `personas`. El campo anterior `cedula` tampoco equivale a un número telefónico, por lo que hay que decidir cómo migrar esos registros.

## Estructura

- `Modelo/Persona.java` define los datos del contacto.
- `BD/Conexion.java` concentra la conexión y el CRUD con consultas preparadas.
- `Servlets/` recibe las peticiones y valida los datos.
- Las vistas JSP y los recursos CSS/JavaScript están en `src/main/webapp`.

## Verificación realizada

Se compiló desde cero con Java 17 y se probó en Tomcat 10.1, Edge y una instancia temporal de MariaDB 10.4. Se comprobaron alta, listado, consulta por ID, edición y eliminación. También se probaron el listado vacío, el mismo número en varios contactos, campos vacíos y demasiado largos, números con caracteres inválidos, IDs ausentes o inexistentes, caracteres especiales en nombres, búsqueda, orden y el formulario móvil. El script se ejecutó dos veces y conservó los datos. Al detener la base, el listado devolvió un error 500.

Estas pruebas no sustituyen una comprobación final con la versión de MySQL y las credenciales que se usarán en la presentación.

Los archivos locales de `.idea` se excluyen de Git para que la ruta de MySQL y la versión de JDK de un integrante no cambien la configuración de los demás.
