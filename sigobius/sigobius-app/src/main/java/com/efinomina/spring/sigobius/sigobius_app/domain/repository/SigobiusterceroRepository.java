package com.efinomina.spring.sigobius.sigobius_app.domain.repository;

import com.efinomina.spring.sigobius.sigobius_app.domain.model.Sigobiustercero;
import com.efinomina.spring.sigobius.sigobius_app.domain.model.SigobiusterceroId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SigobiusterceroRepository extends JpaRepository<Sigobiustercero, SigobiusterceroId> {

    // Métodos de consulta personalizados
    @Query("SELECT e FROM Sigobiustercero e WHERE e.idSigobius = :idSigobius AND e.idTercero = :idTercero")
    @NonNull
    Optional<Sigobiustercero> findByIdSigobiusAndIdTercero(@NonNull @Param("idSigobius") Integer idSigobius, @NonNull @Param("idTercero") Integer idTercero);

    @Query("SELECT e FROM Sigobiustercero e")
    @NonNull
    List<Sigobiustercero> findAll();

    // Métodos adicionales que puedes personalizar según tus necesidades
    // @Query("SELECT e FROM Sigobiustercero e WHERE e.nombre = :nombre")
    // List<Sigobiustercero> findByNombre(@Param("nombre") String nombre);

}
