#!/bin/bash

# Script para generar repositorios JPA automáticamente
REPO_DIR="src/main/java/com/efinomina/spring/sigobius/sigobius_app/domain/repository"
MODEL_DIR="src/main/java/com/efinomina/spring/sigobius/sigobius_app/domain/model"

# Crear directorio si no existe
mkdir -p "$REPO_DIR"

echo "🔧 Generando repositorios JPA..."

# Obtener todas las entidades del directorio model
for entity_file in "$MODEL_DIR"/*.java; do
    if [ -f "$entity_file" ]; then
        # Extraer nombre de la entidad del archivo
        filename=$(basename "$entity_file")
        entity_name="${filename%.*}"
        
        # Generar nombre del repositorio
        repo_name="${entity_name}Repository"
        repo_file="$REPO_DIR/${repo_name}.java"
        
        echo "✅ Generando $repo_name.java"
        
        # Crear contenido del repositorio
        cat > "$repo_file" << EOF
package com.efinomina.spring.sigobius.sigobius_app.domain.repository;

import com.efinomina.spring.sigobius.sigobius_app.domain.model.${entity_name};
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ${repo_name} extends JpaRepository<${entity_name}, Long> {

    // Métodos de consulta personalizados
    @Query("SELECT e FROM ${entity_name} e WHERE e.id = :id")
    Optional<${entity_name}> findById(@Param("id") Long id);

    @Query("SELECT e FROM ${entity_name} e")
    List<${entity_name}> findAll();

    // Métodos adicionales que puedes personalizar según tus necesidades
    // @Query("SELECT e FROM ${entity_name} e WHERE e.nombre = :nombre")
    // List<${entity_name}> findByNombre(@Param("nombre") String nombre);

}
EOF
    fi
done

echo "📁 Repositorios generados en: $REPO_DIR"
echo "📊 Total generados: $(ls -1 "$REPO_DIR"/*.java 2>/dev/null | wc -l)"

