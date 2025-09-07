package com.efinomina.spring.sigobius.sigobius_app.infrastructure.inbound;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class EntityGenerator implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    @Override
    public void run(String... args) throws Exception {
        // Solo ejecutar si se pasa el argumento --generate-entities
        if (args.length > 0 && args[0].equals("--generate-entities")) {
            System.out.println("🔧 Generando entidades JPA desde la base de datos...");
            generateEntities();
        }
    }

    private void generateEntities() {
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
            
            System.out.println("📋 Tablas encontradas: " + tableNames.size());
            
            // Crear directorio para entidades si no existe
            String entityDir = "src/main/java/com/efinomina/spring/sigobius/sigobius_app/domain/model";
            new File(entityDir).mkdirs();
            
            // Generar entidad para cada tabla
            for (String tableName : tableNames) {
                generateEntityForTable(metaData, catalog, tableName, entityDir);
            }
            
            System.out.println("✅ Entidades generadas en: " + entityDir);
            
        } catch (SQLException | IOException e) {
            System.err.println("❌ Error generando entidades: " + e.getMessage());
            e.printStackTrace();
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
        
        System.out.println("📄 Generada entidad: " + className);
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

