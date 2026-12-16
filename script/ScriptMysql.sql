-- CREACION BASE DE DATOS
DROP DATABASE IF EXISTS FATSTOREGYM;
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
                            ID_SUSCRIPCION      INTEGER AUTO_INCREMENT,
                            RUN_CLI             VARCHAR(8)      NOT NULL,
                            DV_CLI              CHAR(1)         NOT NULL,
                            NOMBRE_CLI          VARCHAR(50)     NOT NULL,
                            APPATERNO_CLI       VARCHAR(50)     NOT NULL,
                            APMATERNO_CLI       VARCHAR(50),
                            TELEFONO            INTEGER,
                            CORREO              VARCHAR(100)    NOT NULL,
                            FECHA_INICIO        DATE            NOT NULL,
                            FECHA_TERMINO       DATE            NOT NULL,
                            ID_TIPO_SUS         INTEGER         NOT NULL,
                            ASIGNA_TRAINER      BOOLEAN         NOT NULL,
                            VALOR_SUS           INTEGER         NOT NULL,
                            ESTADO              VARCHAR(10)     NOT NULL DEFAULT 'ACTIVA',
                            CANTIDAD_SESIONES   INTEGER,
                            ACCESO_SPA          BOOLEAN,

                            CONSTRAINT PK_SUSCRIPCION PRIMARY KEY (ID_SUSCRIPCION),

                            CONSTRAINT FK_TIPO_SUSCRIPCION FOREIGN KEY (ID_TIPO_SUS) REFERENCES TIPO_SUSCRIPCION(ID_TIPO)
);

INSERT IGNORE INTO TIPO_SUSCRIPCION VALUES
    (1, 'Mensual', 'Plan de 30 días con un valor base más un monto por cada sesión contratada. Permite elegir entre 1 y 30 sesiones.'),
    (2, 'Anual', 'Plan de 365 días con una tarifa anual fija. Permite agregar entrenador personal y acceso a zona spa, cada uno con un recargo adicional.');