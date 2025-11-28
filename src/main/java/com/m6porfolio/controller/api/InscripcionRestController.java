package com.m6porfolio.controller.api;

import com.m6porfolio.model.Inscripcion;
import com.m6porfolio.service.InscripcionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionRestController {

    @Autowired
    private InscripcionService inscripcionService;

    @PostMapping
    public Inscripcion inscribir(@RequestParam Long cursoId, @RequestParam Long empleadoId) {
        return inscripcionService.inscribir(cursoId, empleadoId);
    }
}
