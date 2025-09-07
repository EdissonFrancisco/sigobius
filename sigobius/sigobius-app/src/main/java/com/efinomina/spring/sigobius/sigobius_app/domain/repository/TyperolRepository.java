package com.efinomina.spring.sigobius.sigobius_app.domain.repository;

import com.efinomina.spring.sigobius.sigobius_app.domain.model.Typerol;
import com.efinomina.spring.sigobius.sigobius_app.domain.model.TyperolId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TyperolRepository extends JpaRepository<Typerol, TyperolId> {

    // Métodos de consulta personalizados
    @Query("SELECT e FROM Typerol e WHERE e.idRol = :idRol AND e.idUser = :idUser")
    @NonNull
    Optional<Typerol> findByIdRolAndIdUser(@NonNull @Param("idRol") Integer idRol, @NonNull @Param("idUser") Integer idUser);

    @Query("SELECT e FROM Typerol e")
    @NonNull
    List<Typerol> findAll();

    // Métodos adicionales que puedes personalizar según tus necesidades
    // @Query("SELECT e FROM Typerol e WHERE e.nombre = :nombre")
    // List<Typerol> findByNombre(@Param("nombre") String nombre);

}
