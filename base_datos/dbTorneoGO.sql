CREATE DATABASE TEST;
USE TEST;

CREATE TABLE TORNEO (
    id_torneo VARCHAR(8) PRIMARY KEY,
    nombre_torneo VARCHAR(20) NOT NULL,
    fecha_inicio DATE NOT NULL,
    fk_org VARCHAR(8),
    fk_est NUMERIC(1),
    fk_cat NUMERIC(1)
);

CREATE TABLE T_RELAMPAGO (
    pk_torneo VARCHAR(8) PRIMARY KEY,
    cant_canchas NUMERIC(1),
    horas_cancha NUMERIC(2)
);

CREATE TABLE T_LIGA (
    pk_torneo VARCHAR(8) PRIMARY KEY,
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

CREATE TABLE INSCRIPCION (
    id_insc VARCHAR(10) PRIMARY KEY,
    fecha_insc DATE NOT NULL,
    fk_equipo VARCHAR(8) NOT NULL,
    fk_tor VARCHAR(8) NOT NULL,
    fk_est_insc NUMERIC(1) NOT NULL
);

CREATE TABLE ESTADO_INSCR (
    id_est_insc NUMERIC(1) PRIMARY KEY,
    desc_estado_insc VARCHAR(10)
);

CREATE TABLE EQUIPO(
    id_equipo VARCHAR(8) PRIMARY KEY,
    nom_equipo VARCHAR(50) NOT NULL,
    cant_jugadores NUMERIC(2) NOT NULL
);

ALTER TABLE TORNEO ADD CONSTRAINT fk_org_tor FOREIGN KEY (fk_org) REFERENCES ORGANIZADOR(id_org);
ALTER TABLE TORNEO ADD CONSTRAINT fk_est_tor FOREIGN KEY (fk_est) REFERENCES ESTADO_TOR(id_est);
ALTER TABLE TORNEO ADD CONSTRAINT fk_cat_tor FOREIGN KEY (fk_cat) REFERENCES CATEGORIA(id_cat);

ALTER TABLE T_RELAMPAGO ADD CONSTRAINT pk_tor_rel FOREIGN KEY (pk_torneo) REFERENCES TORNEO(id_torneo);
ALTER TABLE T_LIGA ADD CONSTRAINT pk_tor_lig FOREIGN KEY (pk_torneo) REFERENCES TORNEO(id_torneo);

ALTER TABLE INSCRIPCION ADD CONSTRAINT fk_equipo_insc FOREIGN KEY (fk_equipo) REFERENCES EQUIPO(id_equipo);
ALTER TABLE INSCRIPCION ADD CONSTRAINT fk_tor_insc FOREIGN KEY (fk_tor) REFERENCES TORNEO(id_torneo);
ALTER TABLE INSCRIPCION ADD CONSTRAINT fk_est_insc FOREIGN KEY (fk_estado_insc) REFERENCES ESTADO_INSCR(id_est_insc);

ALTER TABLE ORGANIZADOR ADD CONSTRAINT uq_correo_org UNIQUE (correo_org);

INSERT INTO CATEGORIA VALUES (1,"Juvenil"),
                             (2, "Adulto"),
                             (3,"Senior");

INSERT INTO ESTADO_TOR VALUES (1, "Planificado"),
                              (2, "Inscripciones Abiertas"),
                              (3, "En curso"),
                              (4, "Finalizado")

INSERT INTO ESTADO_INSC VALUES (1, 'Pendiente'), (2, 'Confirmada'), (3,'Cancelada');


