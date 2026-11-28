CREATE DATABASE TEST;
USE TEST;

CREATE TABLE TORNEO (
    id_torneo VARCHAR(8) PRIMARY KEY,
    nombre_torneo VARCHAR(20) NOT NULL,
    fecha_inicio DATE NOT NULL,
    fk_org VARCHAR(8),
    fk_est NUMERIC(1),
    fk_cat NUMERIC
);

CREATE TABLE T_RELAMPAGO (
    pk_torneo VARCHAR(8) PRIMARY KEY REFERENCES TORNEO(id_torneo),
    cant_canchas NUMERIC(1),
    horas_cancha NUMERIC(2)
);

CREATE TABLE T_LIGA (
    pk_torneo VARCHAR(8) PRIMARY KEY REFERENCES TORNEO(id_torneo),
    jornadas NUMERIC(2) NOT NULL,
    arbitros NUMERIC(1) NOT NULL
);

CREATE TABLE CATEGORIA (
    id_cat NUMERIC(1) PRIMARY KEY,
    desc_cat VARCHAR(7) NOT NULL
);

CREATE TABLE ESTADO_TOR (
    id_est NUMERIC(1) PRIMARY KEY,
    desc_est VARCHAR(22) NOT NULL
);

CREATE TABLE ORGANIZADOR (
    id_org VARCHAR(8) PRIMARY KEY,
    nombre_org VARCHAR(20) NOT NULL,
    correo_org VARCHAR(320) NOT NULL
);

INSERT INTO CATEGORIA VALUES (1,"Juvenil"), (2, "Adulto"), (3,"Senior");

