CREATE DATABASE TEST;
USE TEST;

CREATE TABLE TORNEO (
    id_torneo VARCHAR(8) PRIMARY KEY,
    nombre_torneo VARCHAR(20) NOT NULL,
    fecha_inicio DATE NOT NULL,
    fk_organizador VARCHAR(8),
    fk_estado NUMERIC(1),
    fk_categoria NUMERIC
);

CREATE TABLE T_RELAMPAGO (
    pk_torneo VARCHAR(8) PRIMARY KEY REFERENCES TORNEO(id_torneo),
    cant_canchas NUMERIC(1),
    horas_cancha NUMERIC(2)
);

CREATE TABLE T_LIGA (
    pk_torneo VARCHAR(8) PRIMARY KEY REFERENCES TORNEO(id_torneo),
    jornadas NUMERIC(2),
    arbitros NUMERIC(1)
);