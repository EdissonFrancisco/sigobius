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
@RequestMapping("/api/entities")
public class EntityGeneratorController {

    @Autowired
    private DataSource dataSource;

    @GetMapping("/generate")
    public String generateEntities() {
        try {
            return generateEntitiesFromDatabase();
        } catch (Exception e) {
            return "❌ Error generando entidades: " + e.getMessage();
        }
    }

    @GetMapping("/tables")
    public String listTables() {
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            String catalog = connection.getCatalog();
            
            ResultSet tables = metaData.getTables(catalog, null, "%", new String[]{"TABLE"});
            
            StringBuilder result = new StringBuilder("📋 Tablas en la base de datos:\n\n");
            int count = 0;
            
            while (tables.next()) {
                count++;
                String tableName = tables.getString("TABLE_NAME");
                String tableType = tables.getString("TABLE_TYPE");
                result.append(count).append(". ").append(tableName).append(" (").append(tableType).append(")\n");
            }
            
            result.append("\nTotal: ").append(count).append(" tablas");
            return result.toString();
            
        } catch (SQLException e) {
            return "❌ Error listando tablas: " + e.getMessage();
        }
    }

    private String generateEntitiesFromDatabase() throws SQLException, IOException {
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
            
            // Crear directorio para entidades si no existe
            String entityDir = "src/main/java/com/efinomina/spring/sigobius/sigobius_app/domain/model";
            new File(entityDir).mkdirs();
            
            int generatedCount = 0;
            StringBuilder result = new StringBuilder();
            result.append("🔧 Generando entidades JPA...\n\n");
            
            // Generar entidad para cada tabla
            for (String tableName : tableNames) {
                try {
                    generateEntityForTable(metaData, catalog, tableName, entityDir);
                    generatedCount++;
                    result.append("✅ ").append(tableName).append(" -> ").append(toCamelCase(tableName, true)).append(".java\n");
                } catch (Exception e) {
                    result.append("❌ ").append(tableName).append(": ").append(e.getMessage()).append("\n");
                }
            }
            
            result.append("\n📁 Entidades generadas en: ").append(entityDir);
            result.append("\n📊 Total generadas: ").append(generatedCount).append("/").append(tableNames.size());
            
            return result.toString();
        }
    }

    private void generateEntityForTable(DatabaseMetaData metaData, String catalog, String tableName, String entityDir) 
            throws SQLException, IOException {
        
        String className = toCamelCase(tableName, true);
        String fileName = entityDir + "/" + className + ".java";
        
        StringBuilder entityCode = new StringBuilder();
        entityCode.append("package com.efinomina.spring.sigobius.sigobius_app.domain.model;\n\n");
        entityCode.append("import jakarta.persistence.*;\n");
        entityCode.append("import java.time.LocalDateTime;\n");
        entityCode.append("import java.util.Date;\n\n");
        
        entityCode.append("@Entity\n");
        entityCode.append("@Table(name = \"").append(tableName).append("\")\n");
        entityCode.append("public class ").append(className).append(" {\n\n");
        
        // Obtener columnas de la tabla
        ResultSet columns = metaData.getColumns(catalog, null, tableName, "%");
        List<String> fieldDefinitions = new ArrayList<>();
        List<String> gettersSetters = new ArrayList<>();
        
        while (columns.next()) {
            String columnName = columns.getString("COLUMN_NAME");
            String dataType = columns.getString("TYPE_NAME");
            String isNullable = columns.getString("IS_NULLABLE");
            String columnSize = columns.getString("COLUMN_SIZE");
            
            String fieldName = toCamelCase(columnName, false);
            String javaType = getJavaType(dataType);
            
            // Generar anotaciones JPA
            StringBuilder annotations = new StringBuilder();
            annotations.append("    @Column(name = \"").append(columnName).append("\"");
            
            if ("NO".equals(isNullable)) {
                annotations.append(", nullable = false");
            }
            
            if (columnSize != null && !columnSize.equals("0")) {
                annotations.append(", length = ").append(columnSize);
            }
            
            annotations.append(")");
            
            // Verificar si es clave primaria
            ResultSet primaryKeys = metaData.getPrimaryKeys(catalog, null, tableName);
            boolean isPrimaryKey = false;
            while (primaryKeys.next()) {
                if (columnName.equals(primaryKeys.getString("COLUMN_NAME"))) {
                    isPrimaryKey = true;
                    break;
                }
            }
            
            if (isPrimaryKey) {
                annotations.insert(0, "    @Id\n    @GeneratedValue(strategy = GenerationType.IDENTITY)\n");
            }
            
            // Generar campo
            fieldDefinitions.add(annotations.toString() + "\n    private " + javaType + " " + fieldName + ";");
            
            // Generar getter y setter
            String capitalizedFieldName = toCamelCase(columnName, true);
            gettersSetters.add("\n    public " + javaType + " get" + capitalizedFieldName + "() {\n        return " + fieldName + ";\n    }\n");
            gettersSetters.add("\n    public void set" + capitalizedFieldName + "(" + javaType + " " + fieldName + ") {\n        this." + fieldName + " = " + fieldName + ";\n    }\n");
        }
        
        // Agregar campos
        for (String field : fieldDefinitions) {
            entityCode.append(field).append("\n\n");
        }
        
        // Agregar getters y setters
        for (String getterSetter : gettersSetters) {
            entityCode.append(getterSetter);
        }
        
        entityCode.append("}\n");
        
        // Escribir archivo
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(entityCode.toString());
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

    private String getJavaType(String sqlType) {
        return switch (sqlType.toUpperCase()) {
            case "VARCHAR", "CHAR", "TEXT", "LONGTEXT" -> "String";
            case "INT", "INTEGER" -> "Integer";
            case "BIGINT" -> "Long";
            case "DECIMAL", "NUMERIC" -> "java.math.BigDecimal";
            case "DOUBLE", "FLOAT" -> "Double";
            case "BOOLEAN", "TINYINT" -> "Boolean";
            case "DATE" -> "java.sql.Date";
            case "DATETIME", "TIMESTAMP" -> "LocalDateTime";
            case "TIME" -> "java.sql.Time";
            case "BLOB", "LONGBLOB" -> "byte[]";
            default -> "String";
        };
    }
}

