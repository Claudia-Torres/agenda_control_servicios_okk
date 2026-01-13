-- CREACIÓN DE BASE DE DATOS
CREATE DATABASE IF NOT EXISTS agenda_control_servicios_OKK;
USE agenda_control_servicios_OKK;

---
-- ========================
-- 1. ESTRUCTURAS BASE (Zonas e Inventario)
-- Las tablas ahora están en PLURAL y MINÚSCULAS
-- ========================

-- Tabla de Zonas
CREATE TABLE zonas (
    id_zona INT AUTO_INCREMENT PRIMARY KEY,
    nombre_zona VARCHAR(100) NOT NULL,
    descripcion TEXT
);

-- Tabla de Inventario de Equipo
CREATE TABLE inventarios (
    id_equipo INT AUTO_INCREMENT PRIMARY KEY,
    nombre_equipo VARCHAR(100) NOT NULL,
    descripcion TEXT,
    cantidad INT NOT NULL DEFAULT 0,
    estado ENUM('disponible', 'en_uso', 'mantenimiento') DEFAULT 'disponible',
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

---
-- ========================
-- 2. AUTENTICACIÓN Y GESTIÓN DE USUARIOS
-- ========================

CREATE TABLE usuarios (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) UNIQUE NOT NULL,
    contrasena VARCHAR(255) NOT NULL,
    rol ENUM('administrador','tecnico','cliente') DEFAULT 'cliente',
    id_zona INT NULL, -- Zona principal del usuario
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    -- FK Corregida: Referencia a la tabla 'zonas'
    FOREIGN KEY (id_zona) REFERENCES zonas(id_zona)
);

CREATE TABLE intentos_login (
    id_intento INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT,
    correo_ingresado VARCHAR(100),
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    exito BOOLEAN NOT NULL,
    -- FK Corregida: Referencia a la tabla 'usuarios'
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)
);

CREATE TABLE recuperaciones_contrasena (
    id_recuperacion INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    token VARCHAR(255) NOT NULL,
    fecha_solicitud TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    usado BOOLEAN DEFAULT FALSE,
    -- FK Corregida: Referencia a la tabla 'usuarios'
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)
);

-- Asignación de Técnicos a múltiples Zonas
CREATE TABLE asignaciones_tecnicos_zonas (
    id_asignacion INT AUTO_INCREMENT PRIMARY KEY,
    id_tecnico INT NOT NULL,
    id_zona INT NOT NULL,
    -- FK Corregidas: Referencia a 'usuarios' y 'zonas'
    FOREIGN KEY (id_tecnico) REFERENCES usuarios(id_usuario),
    FOREIGN KEY (id_zona) REFERENCES zonas(id_zona)
);

---
-- ========================
-- 3. SERVICIOS TÉCNICOS
-- ========================

CREATE TABLE servicios (
    id_servicio INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente INT NOT NULL,
    id_tecnico INT,
    id_zona INT NOT NULL,
    descripcion TEXT NOT NULL,
    tipo_servicio VARCHAR(100),
    estado ENUM('pendiente','en_proceso','cumplido','cancelado') DEFAULT 'pendiente',
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    -- FK Corregidas: Referencia a 'usuarios' y 'zonas'
    FOREIGN KEY (id_cliente) REFERENCES usuarios(id_usuario),
    FOREIGN KEY (id_tecnico) REFERENCES usuarios(id_usuario),
    FOREIGN KEY (id_zona) REFERENCES zonas(id_zona)
);

CREATE TABLE citas (
    id_cita INT AUTO_INCREMENT PRIMARY KEY,
    id_servicio INT NOT NULL,
    id_cliente INT NOT NULL,
    id_tecnico INT NOT NULL,
    fecha DATE NOT NULL,
    hora TIME NOT NULL,
    estado ENUM('pendiente','cumplido','cancelado','reprogramada') DEFAULT 'pendiente',
    -- FK Corregidas: Referencia a 'servicios' y 'usuarios'
    FOREIGN KEY (id_servicio) REFERENCES servicios(id_servicio),
    FOREIGN KEY (id_cliente) REFERENCES usuarios(id_usuario),
    FOREIGN KEY (id_tecnico) REFERENCES usuarios(id_usuario)
);

---
-- ========================
-- 4. REPORTES Y NOTIFICACIONES
-- ========================

CREATE TABLE reportes (
    id_reporte INT AUTO_INCREMENT PRIMARY KEY,
    id_tecnico INT NOT NULL,
    id_servicio INT NOT NULL,
    titulo VARCHAR(150),
    descripcion TEXT,
    fecha_reporte TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    -- FK Corregidas: Referencia a 'usuarios' y 'servicios'
    FOREIGN KEY (id_tecnico) REFERENCES usuarios(id_usuario),
    FOREIGN KEY (id_servicio) REFERENCES servicios(id_servicio)
);

CREATE TABLE notificaciones (
    id_notificacion INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    mensaje TEXT NOT NULL,
    leido BOOLEAN DEFAULT FALSE,
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    -- FK Corregida: Referencia a 'usuarios'
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)
);

---
-- ========================
-- 5. FACTURACIÓN Y FINANZAS
-- ========================

CREATE TABLE facturas (
    id_factura INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente INT NOT NULL,
    id_servicio INT,
    total DECIMAL(10,2) NOT NULL,
    estado ENUM('pendiente', 'pagada', 'anulada') DEFAULT 'pendiente',
    fecha_emision TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    -- FK Corregidas: Referencia a 'usuarios' y 'servicios'
    FOREIGN KEY (id_cliente) REFERENCES usuarios(id_usuario),
    FOREIGN KEY (id_servicio) REFERENCES servicios(id_servicio)
);

CREATE TABLE metodos_pago (
    id_metodo INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    tipo ENUM('tarjeta','transferencia','efectivo') NOT NULL,
    detalle VARCHAR(255),
    -- FK Corregida: Referencia a 'usuarios'
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)
);

CREATE TABLE historiales_facturas (
    id_historial INT AUTO_INCREMENT PRIMARY KEY,
    id_factura INT NOT NULL,
    estado_anterior VARCHAR(50),
    estado_nuevo VARCHAR(50),
    fecha_cambio TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    -- FK Corregida: Referencia a 'facturas'
    FOREIGN KEY (id_factura) REFERENCES facturas(id_factura)
);
CREATE TABLE servicio_inventario ( id_servicio INT NOT NULL, id_equipo INT NOT NULL, cantidad_usada INT NOT NULL, PRIMARY KEY (id_servicio, id_equipo), FOREIGN KEY (id_servicio) REFERENCES servicios(id_servicio), FOREIGN KEY (id_equipo) REFERENCES inventarios(id_equipo) );
