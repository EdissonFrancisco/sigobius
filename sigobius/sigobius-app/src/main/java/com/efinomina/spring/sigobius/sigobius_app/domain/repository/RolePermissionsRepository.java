package com.efinomina.spring.sigobius.sigobius_app.domain.repository;

import com.efinomina.spring.sigobius.sigobius_app.domain.model.RolePermissions;
import com.efinomina.spring.sigobius.sigobius_app.domain.model.RolePermissionsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RolePermissionsRepository extends JpaRepository<RolePermissions, RolePermissionsId> {

    // Métodos de consulta personalizados
    @Query("SELECT e FROM RolePermissions e WHERE e.idRol = :idRol AND e.idPermission = :idPermission")
    @NonNull
    Optional<RolePermissions> findByIdRolAndIdPermission(@NonNull @Param("idRol") Integer idRol, @NonNull @Param("idPermission") Integer idPermission);

    @Query("SELECT e FROM RolePermissions e")
    @NonNull
    List<RolePermissions> findAll();

    // Métodos adicionales que puedes personalizar según tus necesidades
    // @Query("SELECT e FROM RolePermissions e WHERE e.nombre = :nombre")
    // List<RolePermissions> findByNombre(@Param("nombre") String nombre);

}
