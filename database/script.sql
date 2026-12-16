-- Ejecutar en MySQL antes de iniciar la aplicación.
-- El script se puede repetir sin borrar contactos existentes.
CREATE DATABASE IF NOT EXISTS personas
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE personas;

CREATE TABLE IF NOT EXISTS persona (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    numero_de_contacto VARCHAR(20) NOT NULL
) ENGINE = InnoDB;
