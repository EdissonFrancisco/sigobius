package com.efinomina.spring.sigobius.sigobius_app.infrastructure.inbound;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@Component
public class DatabaseConnectionTest implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("🔍 Probando conexión a la base de datos...");
        
        try (Connection connection = dataSource.getConnection()) {
            System.out.println("✅ Conexión exitosa!");
            System.out.println("📊 Base de datos: " + connection.getCatalog());
            System.out.println("🔗 URL: " + connection.getMetaData().getURL());
            System.out.println("👤 Usuario: " + connection.getMetaData().getUserName());
            System.out.println("🚗 Driver: " + connection.getMetaData().getDriverName());
            
            // Probar una query simple
            String result = jdbcTemplate.queryForObject("SELECT 'Test query exitosa!' as message", String.class);
            System.out.println("✅ Query de prueba: " + result);
            
        } catch (SQLException e) {
            System.err.println("❌ Error de conexión: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

