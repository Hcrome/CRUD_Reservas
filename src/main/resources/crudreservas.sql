CREATE DATABASE IF NOT EXISTS  CRUDReservas;
USE CRUDReservas;

SET foreign_key_checks = 0;
DROP TABLE IF EXISTS usuario, administrador, usuarionormal, recurso, horario, disponibleen, reserva;
SET foreign_key_checks = 1;

-- tabla usuario --
CREATE TABLE usuario (
	id_usuario INT(3) PRIMARY KEY,
	correo_electronico VARCHAR(100) NOT NULL UNIQUE,
	contraseña VARCHAR(100) NOT NULL,
	nombre VARCHAR(100) NOT NULL UNIQUE,
	fecha_nacimiento DATE,
	tipo_usuario ENUM('Administrador', 'Normal') NOT NULL
);

-- tabla administrador --
CREATE TABLE administrador (
	id_usuario INT(3) PRIMARY KEY,
	telefono_guardia varchar(20) NOT NULL,
	CONSTRAINT fk_admin_usuario FOREIGN KEY (id_usuario)
	REFERENCES usuario(id_usuario)
	ON DELETE CASCADE ON UPDATE CASCADE
);

-- tabla usuarionormal --
CREATE TABLE usuarionormal (
	id_usuario INT(3) PRIMARY KEY,
	direccion VARCHAR (200),
	telefono_movil VARCHAR (20),
	fotografia VARCHAR (255),
	CONSTRAINT fk_normal_usuario FOREIGN KEY (id_usuario)
	REFERENCES usuario(id_usuario)
	ON DELETE CASCADE ON UPDATE CASCADE
);

-- tabla recurso --
CREATE TABLE recurso (
	id_recurso INT(3) PRIMARY KEY,
	nombre VARCHAR(100) NOT NULL,
	descripcion VARCHAR(100),
	ubicacion VARCHAR(100),
	capacidad INT(3)
);

-- tabla horario --
CREATE TABLE horario (
	id_horario INT(3) PRIMARY KEY,
	dia_semana ENUM('Lunes','Martes','Miércoles','Jueves','Viernes','Sábado','Domingo') NOT NULL,
	hora_inicio TIME NOT NULL,
	hora_fin TIME NOT NULL
);

-- tabla disponibleen --
CREATE TABLE disponibleen (
	id_recurso INT(3),
	id_horario INT(3),
	PRIMARY KEY (id_recurso, id_horario),
	constraint fk_disp_recurso FOREIGN KEY (id_recurso) REFERENCES recurso(id_recurso) on DELETE CASCADE,
	CONSTRAINT fk_disp_horario FOREIGN KEY (id_horario) REFERENCES horario(id_horario) ON DELETE CASCADE
);

-- tabla reserva --
CREATE TABLE reserva (
	id_recurso INT(3),
	id_reserva_local INT(3),
	id_usuario INT(3) NOT NULL,
	fecha DATE NOT NULL,
	hora_inicio TIME NOT NULL,
	hora_fin TIME NOT NULL,
	coste DECIMAL (10,2),
	numero_plazas INT(3),
	motivo VARCHAR(20),
	observaciones VARCHAR(20),
	PRIMARY KEY (id_recurso, id_reserva_local),
	CONSTRAINT fk_res_recurso FOREIGN KEY (id_recurso) REFERENCES recurso(id_recurso) ON DELETE CASCADE,
	CONSTRAINT fk_res_usuario FOREIGN KEY (id_usuario) REFERENCES usuarionormal(id_usuario) ON DELETE CASCADE
);

-- insercion de datos ---

INSERT INTO usuario VALUES
(1, 'adrgarber2@alu.edu.gva.es','1111', 'Adrian Andres Garcia Bernabeu', '1989-07-18', 'Administrador'),
(2, 'usuario1@gmail.com', '1111', 'Maria Garcia', '1992-10-10', 'Normal'),
(3, 'usuario2@gmail.com', '1111', 'Luis Lopez', '1995-03-15', 'Normal'),
(4, 'usuario3@gmail.com', '1111', 'Ana Martinez', '2000-12-01', 'Normal'),
(5, 'usuario4@gmail.com', '1111', 'Pedro Gomez', '1988-07-25', 'Normal');

INSERT INTO administrador VALUES(1, '648883855');

INSERT into usuarionormal VALUES
(2, 'Calle Mayor 1', '611222333', 'foto1.jpg'),
(3, 'Av. Libertad 10', '633444555', 'foto2.jpg'),
(4, 'Plaza Sol 5', '655666777', 'foto3.jpg'),
(5, 'Calle Luna 2', '677888999', 'foto4.jpg');

INSERT INTO recurso VALUES
(1, 'Sala de Juntas', 'Sala con proyector', 'Planta 1', 10),
(2, 'Pista Padel', 'Pista de cristal', 'Exterior', 4),
(3, 'Laboratorio', 'Equipos informáticos', 'Planta 2', 20),
(4, 'Gimnasio', 'Maquinas cardio', 'Sótano', 15),
(5, 'Biblioteca', 'Zona silencio', 'Planta 3', 30);

INSERT INTO horario VALUES
(1, 'Lunes', '09:00', '11:00'),
(2, 'Martes', '11:00', '13:00'),
(3, 'Miércoles', '16:00', '18:00'),
(4, 'Jueves', '18:00', '20:00'),
(5, 'Viernes', '08:00', '10:00');

INSERT INTO disponibleen VALUES
(1,1), (1,2), (2,3), (3,4), (4,5);

-- Maria Garcia con id 2 hace dos reservas --

INSERT INTO reserva VALUES 
(1, 101, 2, '2024-06-01', '09:00', '10:00', 15.00, 2, 'Reunion', 'Ok'),
(2, 102, 2, '2024-06-02', '16:00', '17:00', 20.00, 4, 'Deporte', 'Luz'),
(3, 103, 3, '2024-06-03', '10:00', '11:00', 0.00, 1, 'Estudio', 'Ninguna'),
(4, 104, 4, '2024-06-04', '18:00', '19:00', 10.00, 5, 'Curso', 'Urgente'),
(5, 105, 5, '2024-06-05', '08:00', '09:00', 5.00, 2, 'Entreno', 'Personal');

	

	
	
