package com.skillnest.capacitacionJsp.repository;

import com.skillnest.capacitacionJsp.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> { }