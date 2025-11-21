package com.skillnest.capacitacionJsp.controller;

import com.skillnest.capacitacionJsp.model.Curso;
import com.skillnest.capacitacionJsp.model.Empleado;
import com.skillnest.capacitacionJsp.model.Inscripcion;
import com.skillnest.capacitacionJsp.repository.CursoRepository;
import com.skillnest.capacitacionJsp.repository.EmpleadoRepository;
import com.skillnest.capacitacionJsp.repository.InscripcionRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/empleado/cursos")
public class EmpleadoCursoController {

    private final CursoRepository cursoRepo;
    private final EmpleadoRepository empleadoRepo;
    private final InscripcionRepository inscripcionRepo;

    public EmpleadoCursoController(CursoRepository cursoRepo,
                                   EmpleadoRepository empleadoRepo,
                                   InscripcionRepository inscripcionRepo) {
        this.cursoRepo = cursoRepo;
        this.empleadoRepo = empleadoRepo;
        this.inscripcionRepo = inscripcionRepo;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cursos", cursoRepo.findAll());
        return "empleado-cursos";
    }

    // Simples: inscribimos siempre al empleado con id=1 (después lo vinculas con el usuario logueado)
    @PostMapping("/inscribir/{cursoId}")
    public String inscribir(@PathVariable Long cursoId) {
        Curso curso = cursoRepo.findById(cursoId).orElseThrow();
        Empleado empleado = empleadoRepo.findById(1L).orElseThrow(); // TODO: reemplazar por empleado real

        Inscripcion ins = new Inscripcion();
        ins.setCurso(curso);
        ins.setEmpleado(empleado);
        ins.setFechaInscripcion(LocalDate.now());
        inscripcionRepo.save(ins);

        return "redirect:/empleado/cursos";
    }
}