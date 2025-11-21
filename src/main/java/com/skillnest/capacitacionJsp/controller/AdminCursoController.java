package com.skillnest.capacitacionJsp.controller;

import com.skillnest.capacitacionJsp.model.Curso;
import com.skillnest.capacitacionJsp.repository.CursoRepository;
import com.skillnest.capacitacionJsp.repository.InstructorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/cursos")
public class AdminCursoController {

    private final CursoRepository cursoRepo;
    private final InstructorRepository instructorRepo;

    public AdminCursoController(CursoRepository cursoRepo, InstructorRepository instructorRepo) {
        this.cursoRepo = cursoRepo;
        this.instructorRepo = instructorRepo;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cursos", cursoRepo.findAll());
        return "admin-cursos";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("curso", new Curso());
        model.addAttribute("instructores", instructorRepo.findAll());
        return "admin-curso-form";
    }

    @PostMapping
    public String guardar(@ModelAttribute Curso curso) {
        cursoRepo.save(curso);
        return "redirect:/admin/cursos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Curso curso = cursoRepo.findById(id).orElseThrow();
        model.addAttribute("curso", curso);
        model.addAttribute("instructores", instructorRepo.findAll());
        return "admin-curso-form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        cursoRepo.deleteById(id);
        return "redirect:/admin/cursos";
    }
}