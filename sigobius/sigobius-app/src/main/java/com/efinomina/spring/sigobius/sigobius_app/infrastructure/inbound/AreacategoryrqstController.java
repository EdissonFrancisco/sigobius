package com.efinomina.spring.sigobius.sigobius_app.infrastructure.inbound;

import com.efinomina.spring.sigobius.sigobius_app.aplication.service.AreacategoryrqstService;
import com.efinomina.spring.sigobius.sigobius_app.domain.model.Areacategoryrqst;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/areacategoryrqst")
public class AreacategoryrqstController {

    @Autowired
    private AreacategoryrqstService areacategoryrqstService;

    /**
     * Obtener todas las relaciones área-categoría
     */
    @GetMapping
    public ResponseEntity<List<Areacategoryrqst>> getAllAreacategoryrqst() {
        List<Areacategoryrqst> relations = areacategoryrqstService.getAllAreacategoryrqst();
        return ResponseEntity.ok(relations);
    }

    /**
     * Obtener una relación por ID compuesto
     */
    @GetMapping("/{idArea}/{idCtgryrqst}")
    public ResponseEntity<Areacategoryrqst> getAreacategoryrqstById(
            @PathVariable Integer idArea, 
            @PathVariable Integer idCtgryrqst) {
        Optional<Areacategoryrqst> relation = areacategoryrqstService.getAreacategoryrqstById(idArea, idCtgryrqst);
        return relation.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Obtener todas las relaciones por área
     */
    @GetMapping("/area/{idArea}")
    public ResponseEntity<List<Areacategoryrqst>> getAreacategoryrqstByIdArea(@PathVariable Integer idArea) {
        List<Areacategoryrqst> relations = areacategoryrqstService.getAreacategoryrqstByIdArea(idArea);
        return ResponseEntity.ok(relations);
    }

    /**
     * Crear una nueva relación
     */
    @PostMapping
    public ResponseEntity<Areacategoryrqst> createAreacategoryrqst(@RequestBody Areacategoryrqst areacategoryrqst) {
        Areacategoryrqst savedRelation = areacategoryrqstService.saveAreacategoryrqst(areacategoryrqst);
        return ResponseEntity.ok(savedRelation);
    }

    /**
     * Eliminar una relación
     */
    @DeleteMapping("/{idArea}/{idCtgryrqst}")
    public ResponseEntity<Void> deleteAreacategoryrqst(
            @PathVariable Integer idArea, 
            @PathVariable Integer idCtgryrqst) {
        areacategoryrqstService.deleteAreacategoryrqst(idArea, idCtgryrqst);
        return ResponseEntity.noContent().build();
    }

    /**
     * Verificar si existe una relación
     */
    @GetMapping("/exists/{idArea}/{idCtgryrqst}")
    public ResponseEntity<Boolean> existsAreacategoryrqst(
            @PathVariable Integer idArea, 
            @PathVariable Integer idCtgryrqst) {
        boolean exists = areacategoryrqstService.existsAreacategoryrqst(idArea, idCtgryrqst);
        return ResponseEntity.ok(exists);
    }

    /**
     * Contar total de relaciones
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countAreacategoryrqst() {
        long count = areacategoryrqstService.countAreacategoryrqst();
        return ResponseEntity.ok(count);
    }

    /**
     * Información de la tabla areacategoryrqst
     */
    @GetMapping("/info")
    public ResponseEntity<String> getAreacategoryrqstInfo() {
        long totalRelations = areacategoryrqstService.countAreacategoryrqst();
        List<Areacategoryrqst> allRelations = areacategoryrqstService.getAllAreacategoryrqst();
        
        StringBuilder info = new StringBuilder();
        info.append("📊 Información de la tabla 'areacategoryrqst':\n\n");
        info.append("Total de relaciones: ").append(totalRelations).append("\n\n");
        
        if (!allRelations.isEmpty()) {
            info.append("Primeras 5 relaciones:\n");
            allRelations.stream().limit(5).forEach(relation -> {
                info.append("- Área: ").append(relation.getIdArea())
                    .append(", Categoría: ").append(relation.getIdCtgryrqst())
                    .append("\n");
            });
        }
        
        return ResponseEntity.ok(info.toString());
    }
}

