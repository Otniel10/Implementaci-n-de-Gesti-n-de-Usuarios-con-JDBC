-- =========================================================
-- Script de base de datos MySQL para el proyecto JDBC
-- Tabla usada por: com.example.jdbc.Modelo.Persona
-- =========================================================

-- 1. Crear la base de datos (mismo nombre que la URL por defecto en ConexionBD)
CREATE DATABASE IF NOT EXISTS jdbc
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE jdbc;

-- 2. Crear la tabla persona
--    Las columnas coinciden con lo que lee Persona.listar():
--    rs.getInt("id"), rs.getString("nombre"), rs.getString("apellido"), rs.getString("cedula")
DROP TABLE IF EXISTS persona;

CREATE TABLE persona (
    id       INT          NOT NULL AUTO_INCREMENT,
    cedula   VARCHAR(20)  NOT NULL,
    nombre   VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    CONSTRAINT pk_persona PRIMARY KEY (id),
    CONSTRAINT uq_persona_cedula UNIQUE (cedula)
) ENGINE = InnoDB;

-- 3. Datos de prueba
INSERT INTO persona (cedula, nombre, apellido) VALUES
    ('123', 'Juan',  'Perez'),
    ('345', 'Oscar', 'Perez'),
    ('567', 'Gabbi', 'Perez');

-- 4. Verificar
SELECT * FROM persona;
