DROP DATABASE IF EXISTS TORNEOGO;
CREATE DATABASE TORNEOGO;
USE TORNEOGO;

CREATE TABLE TORNEO (
    id_torneo VARCHAR(8) PRIMARY KEY,
    tipo ENUM("LIGA", "RELAMPAGO") NOT NULL,
    nombre_torneo VARCHAR(60) NOT NULL,
    fecha_inicio DATE NOT NULL,
    fk_org VARCHAR(8) NOT NULL,
    fk_est INT NOT NULL DEFAULT 1,
    fk_cat INT NOT NULL
);

CREATE TABLE T_RELAMPAGO (
    pk_torneo VARCHAR(8) PRIMARY KEY,
    cant_canchas INT NOT NULL CHECK (cant_canchas BETWEEN 1 AND 10),
    horas_cancha INT NOT NULL CHECK (horas_cancha BETWEEN 1 AND 12)
);

CREATE TABLE T_LIGA (
    pk_torneo VARCHAR(8) PRIMARY KEY,
    jornadas INT NOT NULL CHECK (jornadas BETWEEN 1 AND 38),
    arbitros INT NOT NULL CHECK (arbitros BETWEEN 1 AND 5)
);

CREATE TABLE CATEGORIA (
    id_cat INT PRIMARY KEY,
    desc_cat VARCHAR(20) NOT NULL
);

CREATE TABLE ESTADO_TOR (
    id_est INT PRIMARY KEY,
    desc_est VARCHAR(30) NOT NULL
);

CREATE TABLE ORGANIZADOR (
    id_org VARCHAR(8) PRIMARY KEY,
    nombre_org VARCHAR(60) NOT NULL,
    correo_org VARCHAR(320) NOT NULL,
    clave_org VARCHAR(64) NOT NULL
);


ALTER TABLE TORNEO ADD CONSTRAINT fk_org_tor FOREIGN KEY (fk_org) REFERENCES ORGANIZADOR(id_org);
ALTER TABLE TORNEO ADD CONSTRAINT fk_est_tor FOREIGN KEY (fk_est) REFERENCES ESTADO_TOR(id_est);
ALTER TABLE TORNEO ADD CONSTRAINT fk_cat_tor FOREIGN KEY (fk_cat) REFERENCES CATEGORIA(id_cat);

ALTER TABLE T_RELAMPAGO ADD CONSTRAINT fk_tor_rel FOREIGN KEY (pk_torneo) REFERENCES TORNEO(id_torneo) ON DELETE CASCADE;
ALTER TABLE T_LIGA ADD CONSTRAINT fk_tor_lig FOREIGN KEY (pk_torneo) REFERENCES TORNEO(id_torneo) ON DELETE CASCADE;

ALTER TABLE ORGANIZADOR ADD CONSTRAINT uq_correo_org UNIQUE (correo_org);

INSERT INTO CATEGORIA VALUES (1,"Juvenil"),
                             (2, "Adulto"),
                             (3,"Senior");

INSERT INTO ESTADO_TOR VALUES (1, "Planificado"),
                              (2, "Inscripciones Abiertas"),
                              (3, "En curso"),
                              (4, "Finalizado");

INSERT INTO ORGANIZADOR VALUES ("ORG-0001", "Torneos Duoc UC SEDE VIÑA", "vina@duocuc.cl", "torneos"),
                               ("ORG-0002", "Torneos Duoc UC SEDE VALPARAISO", "valparaiso@duocuc.cl", "torneos");

INSERT INTO TORNEO VALUES ("TOR-0001", "LIGA", "Liga Primavera", "2026-12-21", "ORG-0001", 2, 2),
                          ("TOR-0002", "RELAMPAGO", "Copa Relámpago Navidad", "2026-12-16", "ORG-0001", 1, 3),
                          ("TOR-0003", "LIGA", "Liga Juvenil Los Robles", "2027-01-10", "ORG-0002", 1, 1),
                          ("TOR-0004", "RELAMPAGO", "Relámpago de Verano", "2027-01-25", "ORG-0002", 3, 2);

INSERT INTO T_LIGA VALUES ("TOR-0001", 10, 3),
                          ("TOR-0003", 8, 2);

INSERT INTO T_RELAMPAGO VALUES ("TOR-0002", 4, 2),
                               ("TOR-0004", 3, 2);