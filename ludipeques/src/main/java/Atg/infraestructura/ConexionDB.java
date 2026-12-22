package Atg.infraestructura;

import Atg.dominio.Configuracion;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private final Configuracion config;

    public ConexionDB(Configuracion config) {
        if (config == null || config.getDBUrl() == null
                || !config.getDBUrl().startsWith("jdbc:mysql:")
                || config.getDBUser() == null || config.getDBUser().isBlank()
                || config.getDBPassword() == null) {
            throw new IllegalArgumentException("Configure DBUrl, DBUser y DBPassword para la entrada DB.");
        }
        this.config = config;
    }

    public Connection abrir() throws SQLException {
        return DriverManager.getConnection(config.getDBUrl(), config.getDBUser(), config.getDBPassword());
    }
}
