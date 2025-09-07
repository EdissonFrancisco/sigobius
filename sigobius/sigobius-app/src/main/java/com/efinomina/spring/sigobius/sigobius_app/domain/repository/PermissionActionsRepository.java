package com.efinomina.spring.sigobius.sigobius_app.domain.repository;

import com.efinomina.spring.sigobius.sigobius_app.domain.model.PermissionActions;
import com.efinomina.spring.sigobius.sigobius_app.domain.model.PermissionActionsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PermissionActionsRepository extends JpaRepository<PermissionActions, PermissionActionsId> {

    // Métodos de consulta personalizados
    @Query("SELECT e FROM PermissionActions e WHERE e.id = :id")
    Optional<PermissionActionsId> findById(@Param("id") Long id);

    @Query("SELECT e FROM PermissionActions e")
    List<PermissionActions> findAllIds();

    // Métodos adicionales que puedes personalizar según tus necesidades
    // @Query("SELECT e FROM PermissionActions e WHERE e.nombre = :nombre")
    // List<PermissionActions> findByNombre(@Param("nombre") String nombre);

}
