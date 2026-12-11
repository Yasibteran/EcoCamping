-- CREACION DELA BASE DE DATOS

CREATE DATABASE ecocamping;

-- SELECCIONAMOS LA BASE DE DATOS
       USE ecocamping;
CREATE TABLE cliente(
    codigo VARCHAR(15)PRIMARY KEY,
    nombre_completo VARCHAR(100)NOT NULL ,
    telefono VARCHAR(9)NOT NULL

);
-- CREACION DE LA TABLA ARRIENDO
CREATE TABLE arriendo(
    codigo VARCHAR(8)PRIMARY KEY,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50)NOT NULL,
    cantidad_dias INT NOT NULL,
    estado VARCHAR(20) NOT NULL,
    codigo_cliente VARCHAR(15)NOT NULL,
    tipo_arriendo VARCHAR(20)NOT NULL,
    capacidad_personas INT,
    impermeable BOOLEAN,
    temperatura_minima INT,
    material VARCHAR(20),
    FOREIGN KEY (codigo_cliente) REFERENCES cliente(codigo)


);