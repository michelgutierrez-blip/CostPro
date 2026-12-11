CREATE DATABASE costproS;
USE costproS;

INSERT INTO tipo_documento (abreviatura, nombre) VALUES
('CC', 'Cédula de Ciudadanía'),
('TI', 'Tarjeta de Identidad'),
('CE', 'Cédula de Extranjería'),
('NIT', 'Número de Identificación Tributaria'),
('PAS', 'Pasaporte');
INSERT INTO roles (rol, descripcion) VALUES
('ROLE_ADMIN', 'Administrador general con acceso total a la configuración, usuarios y reportes del sistema'),
('ROLE_TRABAJADOR', 'Trabajador con acceso limitado a la configuración, usuarios y reportes del sistema'),
('ROLE_CLIENTE', 'Realiza y consulta sus pedidos');