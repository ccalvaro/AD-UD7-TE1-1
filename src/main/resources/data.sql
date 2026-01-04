-- Insertar grupos
INSERT INTO grupo_criminal (nombre, pais, anio_fundacion)
VALUES ('LulzSec', 'United States', 2011);

INSERT INTO grupo_criminal (nombre, pais, anio_fundacion)
VALUES ('LulzSecPeru', 'Peru', 2014);

-- Insertar delincuentes
INSERT INTO delincuente (alias, nombre_real, anio_nacimiento, nacionalidad, id_grupo)
VALUES ('Sabu', 'Héctor Xavier Monsegur', 1983, 'United States', 1);

INSERT INTO delincuente (alias, nombre_real, anio_nacimiento, nacionalidad, id_grupo)
VALUES ('Topiary', 'Jake Leslie Davis', 1992, 'Scotland', 1);

INSERT INTO delincuente (alias, nombre_real, anio_nacimiento, nacionalidad, id_grupo)
VALUES ('Tflow', 'Mustafa Al-Bassam', 1995, 'Iraq-Britain', 1);

INSERT INTO delincuente (alias, nombre_real, anio_nacimiento, nacionalidad, id_grupo)
VALUES ('Cyber-Rat', 'Desconocido', 1997, 'Peru', 2);

INSERT INTO delincuente (alias, nombre_real, anio_nacimiento, nacionalidad, id_grupo)
VALUES ('Desh501', 'Desconocido', 1991, 'Peru', 2);
