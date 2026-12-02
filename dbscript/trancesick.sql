CREATE DATABASE IF NOT EXISTS trancesick;
USE trancesick_db;

CREATE TABLE proveedor (
rut VARCHAR(12) PRIMARY KEY,
razon_social VARCHAR(100) NOT NULL,
telefono VARCHAR(9) NOT NULL
);
CREATE TABLE tipo_articulo (
id_tipo INT PRIMARY KEY AUTO_INCREMENT,
descripcion VARCHAR(30) NOT NULL UNIQUE
);
CREATE TABLE articulo_musical (
codigo VARCHAR(7) PRIMARY KEY,
titulo VARCHAR(100) NOT NULL,
artista VARCHAR(100) NOT NULL,
anio_lanzamiento INT NOT NULL,
estado VARCHAR(20) NOT NULL DEFAULT 'En catálogo',
rut_proveedor VARCHAR(12) NOT NULL,
id_tipo INT NOT NULL,

-- CLASE 1 VALORES cd
cantidad_discos INT,
tipo_edicion VARCHAR(20),
-- CLASE 2 VALORES vinilo
tamanio_pulgadas INT,
velocidad_rpm INT,
-- CLASE 3 VALORES casete
duracion_minutos INT,
tipo_cinta VARCHAR(20),

CONSTRAINT fk_prov_art FOREIGN KEY (rut_proveedor) REFERENCES proveedor(rut),
CONSTRAINT fk_tipart_art FOREIGN KEY (id_tipo) REFERENCES tipo_articulo(id_tipo)
);



-- INSERCIONES DE DATOS
INSERT INTO tipo_articulo (descripcion) VALUES('CD');
INSERT INTO tipo_articulo (descripcion) VALUES('Vinilo');
INSERT INTO tipo_articulo (descripcion) VALUES('Casete');