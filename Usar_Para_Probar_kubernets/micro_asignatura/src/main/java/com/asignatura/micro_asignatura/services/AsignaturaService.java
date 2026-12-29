package com.asignatura.micro_asignatura.services;

import com.asignatura.micro_asignatura.models.entities.Asignatura;

import java.util.List;
import java.util.Optional;

public interface AsignaturaService {
    List<Asignatura> findAll();
    Optional<Asignatura> findById(Long id);
    Asignatura save(Asignatura curso);
    void deleteById(Long id);
}