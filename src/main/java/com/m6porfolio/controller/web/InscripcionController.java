package com.m6porfolio.controller.web;

import com.m6porfolio.model.Empleado;
import com.m6porfolio.repository.EmpleadoRepository;
import com.m6porfolio.service.InscripcionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class InscripcionController {

    @Autowired
    private InscripcionService inscripcionService;

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @PostMapping("/empleado/inscribir")
    public String inscribir(@RequestParam Long cursoId, Authentication authentication) {
        String username = authentication.getName();
        Empleado empleado = empleadoRepository.findByUsuarioUsername(username)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        inscripcionService.inscribir(cursoId, empleado.getId());
        return "redirect:/empleado/cursos?success=true";
    }
}
