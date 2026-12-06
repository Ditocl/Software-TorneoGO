DROP DATABASE IF EXISTS TORNEOGO;
CREATE DATABASE TORNEOGO;
USE TORNEOGO;

CREATE TABLE TORNEO (
                        id_torneo VARCHAR(8) PRIMARY KEY,
                        nombre_torneo VARCHAR(20) NOT NULL,
                        fecha_inicio DATE NOT NULL,
                        fk_org VARCHAR(8) NOT NULL,
                        fk_est NUMERIC(1) NOT NULL,
                        fk_cat NUMERIC(1) NOT NULL
);

CREATE TABLE T_RELAMPAGO (
                             pk_torneo VARCHAR(8) PRIMARY KEY,
                             cant_canchas NUMERIC(1) NOT NULL CHECK (cant_canchas > 0),
                             horas_cancha NUMERIC(2) NOT NULL CHECK (horas_cancha > 0)
);

CREATE TABLE T_LIGA (
                        pk_torneo VARCHAR(8) PRIMARY KEY,
                        jornadas NUMERIC(2) NOT NULL CHECK (jornadas > 0),
                        arbitros NUMERIC(1) NOT NULL CHECK (arbitros > 0)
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
                             correo_org VARCHAR(320) NOT NULL,
                             clave_org VARCHAR(30) NOT NULL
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


