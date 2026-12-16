-- Opcional. Ejecutar solo si existe la base antigua jdbc con la tabla persona.
-- Copia los datos originales a una tabla de resguardo sin modificar jdbc.
-- Ejecutar primero script.sql para crear personas.
USE personas;
CREATE TABLE IF NOT EXISTS persona_legacy (
    id_original INT NOT NULL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    cedula VARCHAR(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT IGNORE INTO persona_legacy (id_original, nombre, apellido, cedula)
SELECT id, nombre, apellido, cedula FROM jdbc.persona;

-- Consultar el respaldo y registrar los teléfonos verificados desde la aplicación.
SELECT * FROM persona_legacy ORDER BY id_original;
