package com.efinomina.spring.sigobius.sigobius_app.aplication.service;

import com.efinomina.spring.sigobius.sigobius_app.domain.model.Areacategoryrqst;
import com.efinomina.spring.sigobius.sigobius_app.domain.model.AreacategoryrqstId;
import com.efinomina.spring.sigobius.sigobius_app.domain.repository.AreacategoryrqstRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AreacategoryrqstService {

    @Autowired
    private AreacategoryrqstRepository areacategoryrqstRepository;

    /**
     * Obtener todas las relaciones área-categoría
     */
    public List<Areacategoryrqst> getAllAreacategoryrqst() {
        return areacategoryrqstRepository.findAll();
    }

    /**
     * Obtener una relación por ID compuesto
     */
    public Optional<Areacategoryrqst> getAreacategoryrqstById(Integer idArea, Integer idCtgryrqst) {
        return areacategoryrqstRepository.findByIdAreaAndIdCtgryrqst(idArea, idCtgryrqst);
    }

    /**
     * Obtener todas las relaciones por área
     */
    public List<Areacategoryrqst> getAreacategoryrqstByIdArea(Integer idArea) {
        return areacategoryrqstRepository.findByIdArea(idArea);
    }

    /**
     * Guardar una nueva relación
     */
    public Areacategoryrqst saveAreacategoryrqst(Areacategoryrqst areacategoryrqst) {
        return areacategoryrqstRepository.save(areacategoryrqst);
    }

    /**
     * Eliminar una relación por ID compuesto
     */
    public void deleteAreacategoryrqst(Integer idArea, Integer idCtgryrqst) {
        AreacategoryrqstId id = new AreacategoryrqstId(idArea, idCtgryrqst);
        areacategoryrqstRepository.deleteById(id);
    }

    /**
     * Verificar si existe una relación
     */
    public boolean existsAreacategoryrqst(Integer idArea, Integer idCtgryrqst) {
        return areacategoryrqstRepository.findByIdAreaAndIdCtgryrqst(idArea, idCtgryrqst).isPresent();
    }

    /**
     * Contar total de relaciones
     */
    public long countAreacategoryrqst() {
        return areacategoryrqstRepository.count();
    }
}

