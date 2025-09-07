package com.efinomina.spring.sigobius.sigobius_app.domain.repository;

import com.efinomina.spring.sigobius.sigobius_app.domain.model.Officeunitserver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OfficeunitserverRepository extends JpaRepository<Officeunitserver, Long> {

    // Métodos de consulta personalizados
    @Query("SELECT e FROM Officeunitserver e WHERE e.id = :id")
    @NonNull
    Optional<Officeunitserver> findById(@NonNull @Param("id") Long id);

    @Query("SELECT e FROM Officeunitserver e")
    @NonNull
    List<Officeunitserver> findAll();

    // Métodos adicionales que puedes personalizar según tus necesidades
    // @Query("SELECT e FROM Officeunitserver e WHERE e.nombre = :nombre")
    // List<Officeunitserver> findByNombre(@Param("nombre") String nombre);

}
