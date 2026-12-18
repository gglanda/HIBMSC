package database;
package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class StructureDB {

    public String createDB(String nameDB) {
        String message = "";
        DBMSConnection dbmsConnection = new DBMSConnection();
        // try with resources --> la conexión siempre se cerrará
        try (Connection myCon = dbmsConnection.connect()) {
            Statement stmtCreateDB = myCon.createStatement();
            stmtCreateDB.executeUpdate("CREATE DATABASE IF NOT EXISTS " + nameDB +
                    " CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return message;
    }

    public String createTables() {
        String message = "";
        DBConnection dbConnection = new DBConnection();
        try (Connection myCon = dbConnection.connect()) {
            Statement stmtCreateTable = myCon.createStatement();

            // Sentencias de borrado si existen para poder hacer modificaciones (en orden inverso por las FK)
            stmtCreateTable.executeUpdate("DROP TABLE IF EXISTS reproducciones");
            stmtCreateTable.executeUpdate("DROP TABLE IF EXISTS oyentes");
            stmtCreateTable.executeUpdate("DROP TABLE IF EXISTS canciones");
            stmtCreateTable.executeUpdate("DROP TABLE IF EXISTS artistas");

            // Sentencias de creación de las tablas
            stmtCreateTable.executeUpdate("CREATE TABLE artistas (\n" +
                    "    id_artista     INT AUTO_INCREMENT,\n" +
                    "    nombre         VARCHAR(100) NOT NULL,\n" +
                    "    pais           VARCHAR(50),\n" +
                    "    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,\n" +
                    "    CONSTRAINT pk_artistas PRIMARY KEY (id_artista)\n" +
                    ")");

            stmtCreateTable.executeUpdate("CREATE TABLE canciones (\n" +
                    "    id_cancion        INT AUTO_INCREMENT,\n" +
                    "    titulo            VARCHAR(150) NOT NULL,\n" +
                    "    duracion_segundos INT NOT NULL,\n" +
                    "    genero            VARCHAR(50),\n" +
                    "    fecha_lanzamiento DATE,\n" +
                    "    id_artista        INT NOT NULL,\n" +
                    "    CONSTRAINT pk_canciones PRIMARY KEY (id_cancion),\n" +
                    "    CONSTRAINT fk_canciones_artista FOREIGN KEY (id_artista)\n" +
                    "        REFERENCES artistas (id_artista)\n" +
                    "        ON DELETE CASCADE\n" +
                    ")");

            stmtCreateTable.executeUpdate("CREATE TABLE oyentes (\n" +
                    "    id_oyente      INT AUTO_INCREMENT,\n" +
                    "    nombre_usuario VARCHAR(50) NOT NULL,\n" +
                    "    email          VARCHAR(100) NOT NULL,\n" +
                    "    pais           VARCHAR(50),\n" +
                    "    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,\n" +
                    "    CONSTRAINT pk_oyentes PRIMARY KEY (id_oyente),\n" +
                    "    CONSTRAINT uq_oyentes_nombre_usuario UNIQUE (nombre_usuario),\n" +
                    "    CONSTRAINT uq_oyentes_email UNIQUE (email)\n" +
                    ")");

            stmtCreateTable.executeUpdate("CREATE TABLE reproducciones (\n" +
                    "    id_reproduccion    BIGINT AUTO_INCREMENT,\n" +
                    "    id_oyente          INT NOT NULL,\n" +
                    "    id_cancion         INT NOT NULL,\n" +
                    "    fecha_reproduccion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,\n" +
                    "    CONSTRAINT pk_reproducciones PRIMARY KEY (id_reproduccion),\n" +
                    "    CONSTRAINT fk_reproducciones_oyente FOREIGN KEY (id_oyente)\n" +
                    "        REFERENCES oyentes (id_oyente)\n" +
                    "        ON DELETE CASCADE,\n" +
                    "    CONSTRAINT fk_reproducciones_cancion FOREIGN KEY (id_cancion)\n" +
                    "        REFERENCES canciones (id_cancion)\n" +
                    "        ON DELETE CASCADE\n" +
                    ")");

            // Índices creados por separado como en la plantilla
            stmtCreateTable.executeUpdate("CREATE INDEX idx_cancion ON reproducciones (id_cancion)");
            stmtCreateTable.executeUpdate("CREATE INDEX idx_oyente ON reproducciones (id_oyente)");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return message;
    }

    public String insertData() {
        String message = "";
        DBConnection dbConnection = new DBConnection();
        try (Connection myCon = dbConnection.connect()) {
            Statement stmtInsert = myCon.createStatement();

            stmtInsert.executeUpdate("INSERT INTO artistas (nombre, pais) VALUES\n" +
                    "('Rosalía', 'España'),\n" +
                    "('C. Tangana', 'España'),\n" +
                    "('Daft Punk', 'Francia')");

            stmtInsert.executeUpdate("INSERT INTO canciones (titulo, duracion_segundos, genero, fecha_lanzamiento, id_artista) VALUES\n" +
                    "('Despechá', 157, 'Pop', '2022-07-28', 1),\n" +
                    "('Saoko', 137, 'Urbano', '2022-02-04', 1),\n" +
                    "('Tú Me Dejaste De Querer', 198, 'Flamenco Pop', '2020-11-06', 2),\n" +
                    "('Get Lucky', 369, 'Electrónica', '2013-04-19', 3)");

            stmtInsert.executeUpdate("INSERT INTO oyentes (nombre_usuario, email, pais) VALUES\n" +
                    "('laura_m', 'laura@ejemplo.es', 'España'),\n" +
                    "('carlos99', 'carlos@ejemplo.es', 'México'),\n" +
                    "('ana_bcn', 'ana@ejemplo.es', 'España')");

            stmtInsert.executeUpdate("INSERT INTO reproducciones (id_oyente, id_cancion) VALUES\n" +
                    "(1, 1), (1, 1), (1, 3),\n" +
                    "(2, 4), (2, 1),\n" +
                    "(3, 1), (3, 2), (3, 3)");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return message;
    }
}