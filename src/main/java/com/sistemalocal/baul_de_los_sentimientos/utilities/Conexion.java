package com.sistemalocal.baul_de_los_sentimientos.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Conexion {

    @Value("${spring.datasource.url}")
    private String url;
    @Value("${spring.datasource.username}")
    private String userLog;
    @Value("${spring.datasource.password}")
    private String contrasena;

    private Connection conectar = null;
    private static final Logger logger = LoggerFactory.getLogger(Conexion.class);

    public Connection obtenerConexion() {

        if (conectar == null) {
            try {
                conectar = DriverManager.getConnection(url, userLog, contrasena);
                logger.info(" conexion establecida. ");
            } catch (SQLException e) {
                logger.error("Error al hacer la conexion: {}", e.getMessage());
            }
        }
        return conectar;
    }

    public Connection cerrarConexion() {

        if (conectar != null) {
            try {
                conectar.close();
                logger.info("Conexion cerrada correctamente");
            } catch (SQLException e) {
                logger.error("Error al cerrar la conexion: {}", e.getMessage());
            }
        }
        return conectar;
    }
}
