package com.skillnest.capacitacionJsp.repository;


import com.skillnest.capacitacionJsp.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> { }