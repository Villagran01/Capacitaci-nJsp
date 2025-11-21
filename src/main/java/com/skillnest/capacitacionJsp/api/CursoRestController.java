package com.skillnest.capacitacionJsp.api;

import com.skillnest.capacitacionJsp.model.Curso;
import com.skillnest.capacitacionJsp.model.Empleado;
import com.skillnest.capacitacionJsp.model.Inscripcion;
import com.skillnest.capacitacionJsp.repository.CursoRepository;
import com.skillnest.capacitacionJsp.repository.EmpleadoRepository;
import com.skillnest.capacitacionJsp.repository.InscripcionRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CursoRestController {

    private final CursoRepository cursoRepo;
    private final EmpleadoRepository empleadoRepo;
    private final InscripcionRepository inscripcionRepo;

    public CursoRestController(CursoRepository cursoRepo,
                               EmpleadoRepository empleadoRepo,
                               InscripcionRepository inscripcionRepo) {
        this.cursoRepo = cursoRepo;
        this.empleadoRepo = empleadoRepo;
        this.inscripcionRepo = inscripcionRepo;
    }

    @GetMapping("/cursos")
    public List<Curso> listarCursos() {
        return cursoRepo.findAll();
    }

    // DTO simple para la inscripción vía REST
    public record InscripcionRequest(Long cursoId, Long empleadoId) { }

    @PostMapping("/inscripciones")
    public Inscripcion inscribir(@RequestBody InscripcionRequest request) {
        Curso curso = cursoRepo.findById(request.cursoId()).orElseThrow();
        Empleado empleado = empleadoRepo.findById(request.empleadoId()).orElseThrow();

        Inscripcion ins = new Inscripcion();
        ins.setCurso(curso);
        ins.setEmpleado(empleado);
        ins.setFechaInscripcion(LocalDate.now());
        return inscripcionRepo.save(ins);
    }
}