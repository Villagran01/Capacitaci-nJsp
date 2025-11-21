package com.skillnest.capacitacionJsp.repository;

import com.skillnest.capacitacionJsp.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepository extends JpaRepository<Instructor, Long> { }