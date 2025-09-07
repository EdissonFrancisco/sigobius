#!/bin/bash

# Script para corregir entidades con claves primarias compuestas
MODEL_DIR="src/main/java/com/efinomina/spring/sigobius/sigobius_app/domain/model"

echo "🔧 Corrigiendo entidades con claves primarias compuestas..."

# Lista de entidades que necesitan corrección
entities_to_fix=(
    "Areacategoryrqst"
    "Sigobiustercero"
    "Typerol"
)

for entity in "${entities_to_fix[@]}"; do
    entity_file="$MODEL_DIR/${entity}.java"
    
    if [ -f "$entity_file" ]; then
        echo "✅ Corrigiendo $entity.java"
        
        # Crear backup
        cp "$entity_file" "${entity_file}.backup"
        
        # Reemplazar el contenido con la versión corregida
        cat > "$entity_file" << 'EOF'
package com.efinomina.spring.sigobius.sigobius_app.domain.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "${entity_name_lower}")
public class ${entity} {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

EOF
        
        # Extraer los campos existentes (excluyendo los @Id duplicados)
        grep -E "private [A-Za-z]+ [a-zA-Z]+;" "$entity_file.backup" | grep -v "@Id" >> "$entity_file"
        
        # Agregar getters y setters
        echo "" >> "$entity_file"
        echo "    public Long getId() {" >> "$entity_file"
        echo "        return id;" >> "$entity_file"
        echo "    }" >> "$entity_file"
        echo "" >> "$entity_file"
        echo "    public void setId(Long id) {" >> "$entity_file"
        echo "        this.id = id;" >> "$entity_file"
        echo "    }" >> "$entity_file"
        echo "" >> "$entity_file"
        
        # Agregar los getters y setters existentes
        grep -A 1 "public [A-Za-z]+ get" "$entity_file.backup" >> "$entity_file"
        grep -A 1 "public void set" "$entity_file.backup" >> "$entity_file"
        
        echo "}" >> "$entity_file"
        
        # Limpiar backup
        rm "${entity_file}.backup"
    fi
done

echo "✅ Entidades corregidas"

