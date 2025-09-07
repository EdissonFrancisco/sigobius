package com.efinomina.spring.sigobius.sigobius_app.infrastructure.inbound;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@RestController
public class TestController {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/test-db")
    public String testDatabaseConnection() {
        try (Connection connection = dataSource.getConnection()) {
            String dbName = connection.getCatalog();
            String dbUrl = connection.getMetaData().getURL();
            String dbUser = connection.getMetaData().getUserName();
            
            return String.format("""
                ✅ Conexión exitosa a la base de datos!
                
                📊 Información de conexión:
                - Base de datos: %s
                - URL: %s
                - Usuario: %s
                - Driver: %s
                """, 
                dbName, dbUrl, dbUser, 
                connection.getMetaData().getDriverName());
                
        } catch (SQLException e) {
            return "❌ Error de conexión: " + e.getMessage();
        }
    }

    @GetMapping("/test-query")
    public String testQuery() {
        try {
            String result = jdbcTemplate.queryForObject("SELECT 'Conexión exitosa!' as message", String.class);
            return "✅ Query ejecutada correctamente: " + result;
        } catch (Exception e) {
            return "❌ Error en query: " + e.getMessage();
        }
    }
}

