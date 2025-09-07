package com.efinomina.spring.sigobius.sigobius_app.domain.repository;

import com.efinomina.spring.sigobius.sigobius_app.domain.model.SigobiusTm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SigobiusTmRepository extends JpaRepository<SigobiusTm, Long> {

    // Métodos de consulta personalizados
    @Query("SELECT e FROM SigobiusTm e WHERE e.id = :id")
    @NonNull
    Optional<SigobiusTm> findById(@NonNull @Param("id") Long id);

    @Query("SELECT e FROM SigobiusTm e")
    @NonNull
    List<SigobiusTm> findAll();

    // Métodos adicionales que puedes personalizar según tus necesidades
    // @Query("SELECT e FROM SigobiusTm e WHERE e.nombre = :nombre")
    // List<SigobiusTm> findByNombre(@Param("nombre") String nombre);

}
