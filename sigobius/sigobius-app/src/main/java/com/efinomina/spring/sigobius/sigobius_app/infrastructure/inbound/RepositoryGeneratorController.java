package com.efinomina.spring.sigobius.sigobius_app.infrastructure.inbound;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/repositories")
public class RepositoryGeneratorController {

    @Autowired
    private DataSource dataSource;

    @GetMapping("/generate")
    public String generateRepositories() {
        try {
            return generateRepositoriesFromDatabase();
        } catch (Exception e) {
            return "❌ Error generando repositorios: " + e.getMessage();
        }
    }

    private String generateRepositoriesFromDatabase() throws SQLException, IOException {
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            String catalog = connection.getCatalog();
            
            // Obtener todas las tablas
            ResultSet tables = metaData.getTables(catalog, null, "%", new String[]{"TABLE"});
            
            List<String> tableNames = new ArrayList<>();
            while (tables.next()) {
                String tableName = tables.getString("TABLE_NAME");
                tableNames.add(tableName);
            }
            
            // Crear directorio para repositorios si no existe
            String repoDir = "src/main/java/com/efinomina/spring/sigobius/sigobius_app/domain/repository";
            new File(repoDir).mkdirs();
            
            int generatedCount = 0;
            StringBuilder result = new StringBuilder();
            result.append("🔧 Generando repositorios JPA...\n\n");
            
            // Generar repositorio para cada tabla
            for (String tableName : tableNames) {
                try {
                    generateRepositoryForTable(tableName, repoDir);
                    generatedCount++;
                    String entityName = toCamelCase(tableName, true);
                    result.append("✅ ").append(tableName).append(" -> ").append(entityName).append("Repository.java\n");
                } catch (Exception e) {
                    result.append("❌ ").append(tableName).append(": ").append(e.getMessage()).append("\n");
                }
            }
            
            result.append("\n📁 Repositorios generados en: ").append(repoDir);
            result.append("\n📊 Total generados: ").append(generatedCount).append("/").append(tableNames.size());
            
            return result.toString();
        }
    }

    private void generateRepositoryForTable(String tableName, String repoDir) throws IOException {
        String entityName = toCamelCase(tableName, true);
        String repoName = entityName + "Repository";
        String fileName = repoDir + "/" + repoName + ".java";
        
        StringBuilder repoCode = new StringBuilder();
        repoCode.append("package com.efinomina.spring.sigobius.sigobius_app.domain.repository;\n\n");
        repoCode.append("import com.efinomina.spring.sigobius.sigobius_app.domain.model.").append(entityName).append(";\n");
        repoCode.append("import org.springframework.data.jpa.repository.JpaRepository;\n");
        repoCode.append("import org.springframework.data.jpa.repository.Query;\n");
        repoCode.append("import org.springframework.data.repository.query.Param;\n");
        repoCode.append("import org.springframework.stereotype.Repository;\n\n");
        repoCode.append("import java.util.List;\n");
        repoCode.append("import java.util.Optional;\n\n");
        
        repoCode.append("@Repository\n");
        repoCode.append("public interface ").append(repoName).append(" extends JpaRepository<").append(entityName).append(", Long> {\n\n");
        
        // Agregar métodos de consulta comunes
        repoCode.append("    // Métodos de consulta personalizados\n");
        repoCode.append("    @Query(\"SELECT e FROM ").append(entityName).append(" e WHERE e.id = :id\")\n");
        repoCode.append("    Optional<").append(entityName).append("> findById(@Param(\"id\") Long id);\n\n");
        
        repoCode.append("    @Query(\"SELECT e FROM ").append(entityName).append(" e\")\n");
        repoCode.append("    List<").append(entityName).append("> findAll();\n\n");
        
        repoCode.append("    // Métodos adicionales que puedes personalizar según tus necesidades\n");
        repoCode.append("    // @Query(\"SELECT e FROM ").append(entityName).append(" e WHERE e.nombre = :nombre\")\n");
        repoCode.append("    // List<").append(entityName).append("> findByNombre(@Param(\"nombre\") String nombre);\n\n");
        
        repoCode.append("}\n");
        
        // Escribir archivo
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(repoCode.toString());
        }
    }

    private String toCamelCase(String input, boolean capitalizeFirst) {
        String[] parts = input.toLowerCase().split("_");
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];
            if (part.length() > 0) {
                if (i == 0 && !capitalizeFirst) {
                    result.append(part);
                } else {
                    result.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
                }
            }
        }
        
        return result.toString();
    }
}

