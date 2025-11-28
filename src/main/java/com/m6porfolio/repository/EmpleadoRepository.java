package com.m6porfolio.repository;

import com.m6porfolio.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    Optional<Empleado> findByEmail(String email);

    Optional<Empleado> findByUsuarioUsername(String username);
}
