-- CREACION BASE DE DATOS
DROP TABLE IF EXISTS FATSTOREGYM;
CREATE DATABASE FATSTOREGYM;
USE FATSTOREGYM;

-- TABLA TIPO_SUSCRIPCION
CREATE TABLE TIPO_SUSCRIPCION(
                                 ID_TIPO             INTEGER,
                                 NOMBRE              VARCHAR(20) NOT NULL,
                                 DESCRIPCION         VARCHAR(200) NOT NULL,

                                 CONSTRAINT PK_TIPO PRIMARY KEY (ID_TIPO)
);

-- TABLA SUSCRIPCION
CREATE TABLE SUSCRIPCION(
                            ID_SUSCRIPCION      VARCHAR(7),
                            RUN_CLI             VARCHAR(8) NOT NULL,
                            DV_CLI CHAR         NOT NULL,
                            NOMBRE_CLI          VARCHAR(40) NOT NULL,
                            APPATERNO_CLI       VARCHAR(20) NOT NULL,
                            APMATERNO_CLI       VARCHAR(20) NOT NULL,
                            TELEFONO            INTEGER,
                            CORREO              VARCHAR(30) NOT NULL,
                            FECHA_INICIO DATE   NOT NULL,
                            FECHA_TERMINO DATE  NOT NULL,
                            ID_TIPO_SUS         INTEGER NOT NULL,
                            ASIGNA_TRAINER      BOOLEAN NOT NULL,
                            VALOR_SUS           INTEGER NOT NULL,

                            CONSTRAINT PK_SUSCRIPCION PRIMARY KEY (ID_SUSCRIPCION),

                            CONSTRAINT FK_TIPO_SUSCRIPCION FOREIGN KEY (ID_TIPO_SUS) REFERENCES TIPO_SUSCRIPCION(ID_TIPO)
);

-- DATOS INICIALES
INSERT INTO TIPO_SUSCRIPCION VALUES(
                                       001, 'Mensual', 'Plan de 30 días con un valor base mas un monto por cada sesion contratada.
                    Permite elegir entre 1 y 30 sesiones y, si se desea el acceso a las maquinas.'
                                   );tipo_suscripcion

INSERT INTO TIPO_SUSCRIPCION VALUES(
    002, 'Anual', 'Plan de 365 días con una tarifa anual fija. Permite agregar entrenador personal y
                    acceso a zona spa, cada uno con un recargo adicional.'
);