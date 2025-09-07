package com.efinomina.spring.sigobius.sigobius_app.domain.repository;

import com.efinomina.spring.sigobius.sigobius_app.domain.model.Areacategoryrqst;
import com.efinomina.spring.sigobius.sigobius_app.domain.model.AreacategoryrqstId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AreacategoryrqstRepository extends JpaRepository<Areacategoryrqst, AreacategoryrqstId> {

    // Métodos de consulta personalizados
    @Query("SELECT e FROM Areacategoryrqst e WHERE e.idArea = :idArea AND e.idCtgryrqst = :idCtgryrqst")
    @NonNull
    Optional<Areacategoryrqst> findByIdAreaAndIdCtgryrqst(@NonNull @Param("idArea") Integer idArea, @NonNull @Param("idCtgryrqst") Integer idCtgryrqst);

    @Query("SELECT e FROM Areacategoryrqst e")
    @NonNull
    List<Areacategoryrqst> findAll();

    // Métodos adicionales que puedes personalizar según tus necesidades
    @Query("SELECT e FROM Areacategoryrqst e WHERE e.idArea = :idArea")
    @NonNull
    List<Areacategoryrqst> findByIdArea(@NonNull @Param("idArea") Integer idArea);

}
