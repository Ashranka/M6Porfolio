package com.m6porfolio.controller.web;

import com.m6porfolio.model.Curso;
import com.m6porfolio.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/cursos")
public class AdminCursoController {

    @Autowired
    private CursoService cursoService;

    @GetMapping
    public String listarCursos(Model model) {
        model.addAttribute("cursos", cursoService.findAll());
        return "admin/cursos";
    }

    @PostMapping
    public String crearCurso(Curso curso) {
        cursoService.save(curso);
        return "redirect:/admin/cursos";
    }
}
