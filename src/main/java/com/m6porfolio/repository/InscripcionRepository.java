package com.m6porfolio.repository;

import com.m6porfolio.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {
    List<Inscripcion> findByEmpleadoId(Long empleadoId);
}
