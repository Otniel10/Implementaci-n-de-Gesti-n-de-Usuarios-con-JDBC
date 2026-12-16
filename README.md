# Gestión de Usuarios con JDBC

Agenda de contactos web hecha con **Java 17, Servlets/JSP (Jakarta EE 10) y JDBC sobre MySQL**.
Permite listar, buscar, registrar, editar y eliminar personas (cédula, nombre y apellido).

## Requisitos

| Herramienta | Versión |
|---|---|
| JDK | 17 o superior |
| MySQL Server | 8.x |
| Apache Tomcat | 10.1.x (usa `jakarta.servlet` 6.0; Tomcat 9 o anterior **no** sirve) |
| Maven | No hace falta instalarlo: el proyecto trae el wrapper `mvnw` |

Opcional: IntelliJ IDEA (Ultimate o con el plugin de Tomcat) o MySQL Workbench.

## 1. Clonar el repositorio

```bash
git clone https://github.com/Otniel10/Implementaci-n-de-Gesti-n-de-Usuarios-con-JDBC.git
cd Implementaci-n-de-Gesti-n-de-Usuarios-con-JDBC
```

## 2. Crear la base de datos con el script SQL

El script [`database/script.sql`](database/script.sql) crea la base de datos `jdbc`, la tabla `persona`
y carga tres registros de prueba.

> ⚠️ El script hace `DROP TABLE IF EXISTS persona`: si ya tenías datos en esa tabla, se borran.

**Opción A: desde la terminal**

```bash
mysql -u root -p < database/script.sql
```

Reemplaza `root` por tu usuario de MySQL; te pedirá la contraseña.

**Opción B: desde MySQL Workbench (u otro cliente)**

Abre `database/script.sql`, conéctate a tu servidor y ejecuta el script completo (⚡).

Al final verás el resultado de `SELECT * FROM persona;` con los tres contactos de prueba.

## 3. Configurar tus credenciales

La conexión se define en
[`src/main/java/com/example/jdbc/BD/ConexionBD.java`](src/main/java/com/example/jdbc/BD/ConexionBD.java).
Los datos se leen de **variables de entorno**; si una no existe, se usa el valor por defecto:

| Variable | Valor por defecto |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/jdbc?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC` |
| `DB_USER` | `root` |
| `DB_PASSWORD` | *(vacía)* |

Si tu MySQL usa `root` **sin contraseña** en el puerto `3306`, no tienes que configurar nada.
En cualquier otro caso, define las variables que cambien. Las variables deben estar visibles
**para el proceso de Tomcat**, no solo para tu terminal.

**En IntelliJ IDEA** (recomendado): *Run → Edit Configurations… → tu configuración de Tomcat →
pestaña Startup/Connection → Run → Environment variables* y agrega, por ejemplo:

```
DB_USER=root
DB_PASSWORD=tu_contraseña
```

**Windows (PowerShell), para la sesión actual** (luego arranca Tomcat desde esa misma ventana):

```powershell
$env:DB_USER = "root"
$env:DB_PASSWORD = "tu_contraseña"
```

Para dejarlas guardadas en Windows usa `setx DB_PASSWORD "tu_contraseña"` y abre una terminal nueva
(o reinicia IntelliJ) para que se apliquen.

**Linux / macOS:**

```bash
export DB_USER=root
export DB_PASSWORD=tu_contraseña
```

o crea `TOMCAT/bin/setenv.sh` con esas mismas líneas para que Tomcat las cargue siempre.

**Otro puerto, host o nombre de base de datos:** define `DB_URL` completa, por ejemplo
`jdbc:mysql://localhost:3307/jdbc?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`.

> No escribas tu contraseña dentro de `ConexionBD.java`: ese archivo se sube al repositorio.

## 4. Compilar

```bash
# Windows
mvnw.cmd clean package

# Linux / macOS
./mvnw clean package
```

Se genera `target/JDBC-1.0-SNAPSHOT.war`.

## 5. Desplegar y abrir la aplicación

**Con IntelliJ IDEA**

1. *Run → Edit Configurations… → + → Tomcat Server → Local* y selecciona tu instalación de Tomcat 10.1.
2. En la pestaña *Deployment* agrega el artefacto **`JDBC:war exploded`** y pon como
   *Application context* `/JDBC` (o el que prefieras).
3. Configura las variables de entorno del paso 3 y ejecuta ▶.

**Con Tomcat por tu cuenta**

1. Copia el `.war` a la carpeta `webapps` de Tomcat, renombrado a `JDBC.war`:
   ```bash
   cp target/JDBC-1.0-SNAPSHOT.war $CATALINA_HOME/webapps/JDBC.war
   ```
2. Arranca Tomcat (`bin/startup.bat` en Windows o `bin/startup.sh` en Linux/macOS)
   desde una terminal que tenga las variables de entorno definidas.

Luego abre <http://localhost:8080/JDBC/>: te redirige a la lista de contactos (`/listar`).

## Rutas de la aplicación

| Ruta | Función |
|---|---|
| `/listar` | Lista de contactos con búsqueda, orden y paginación |
| `/registrar` | Formulario para registrar una persona |
| `/ActualizarPersona?id=N` | Editar la persona con ese ID |
| `/EliminarPersona?id=N` | Confirmar y eliminar la persona con ese ID |

## Estructura

```
database/script.sql                     Script de creación de la base de datos
src/main/java/com/example/jdbc/
├── BD/ConexionBD.java                  Conexión JDBC (lee DB_URL, DB_USER, DB_PASSWORD)
├── Modelo/Persona.java                 Modelo y operaciones CRUD con PreparedStatement
└── Servlets/                           Controladores: listar, registrar, actualizar, eliminar
src/main/webapp/                        Vistas JSP, estilos y scripts
```

## Problemas frecuentes

| Error | Causa probable |
|---|---|
| `Access denied for user 'root'@'localhost'` | Contraseña incorrecta o `DB_PASSWORD` no llegó a Tomcat (revisa el paso 3). |
| `Unknown database 'jdbc'` | No ejecutaste `database/script.sql`, o `DB_URL` apunta a otra base. |
| `Communications link failure` | MySQL no está encendido o escucha en otro puerto/host. |
| `ClassNotFoundException: jakarta.servlet...` o 404 en todas las rutas | Estás usando Tomcat 9 o anterior; usa Tomcat 10.1. |
