package com.m6porfolio.service;

import com.m6porfolio.model.Curso;
import com.m6porfolio.model.Empleado;
import com.m6porfolio.model.Inscripcion;
import com.m6porfolio.repository.CursoRepository;
import com.m6porfolio.repository.EmpleadoRepository;
import com.m6porfolio.repository.InscripcionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class InscripcionService {
    @Autowired
    private InscripcionRepository inscripcionRepository;
    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private EmpleadoRepository empleadoRepository;

    public Inscripcion inscribir(Long cursoId, Long empleadoId) {
        Curso curso = cursoRepository.findById(cursoId).orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        Empleado empleado = empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setCurso(curso);
        inscripcion.setEmpleado(empleado);
        inscripcion.setFechaInscripcion(LocalDate.now());

        return inscripcionRepository.save(inscripcion);
    }
}
