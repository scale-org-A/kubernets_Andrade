package com.asignatura.micro_asignatura.controllers;

import com.asignatura.micro_asignatura.models.entities.Asignatura;
import com.asignatura.micro_asignatura.services.AsignaturaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/asignaturas")
public class AsignaturaController {

    @Autowired
    private AsignaturaService asignaturaService;

    // Obtener todas las asignaturas
    @GetMapping
    public ResponseEntity<List<Asignatura>> findAll() {
        List<Asignatura> asignaturas = asignaturaService.findAll();
        return new ResponseEntity<>(asignaturas, HttpStatus.OK);
    }

    // Buscar una asignatura por ID
    @GetMapping("/{id}")
    public ResponseEntity<Asignatura> findById(@PathVariable Long id) {
        Optional<Asignatura> asignatura = asignaturaService.findById(id);
        return asignatura.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Crear una nueva asignatura
    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody Asignatura asignatura, BindingResult result) {
        // Validar errores
        if (result.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            result.getFieldErrors().forEach(error ->
                    errors.put(error.getField(), error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(errors);
        }
        // Guardar la asignatura si no hay errores
        Asignatura nuevaAsignatura = asignaturaService.save(asignatura);
        return new ResponseEntity<>(nuevaAsignatura, HttpStatus.CREATED);
    }


    // Actualizar una asignatura existente
    @PutMapping("/{id}")
    public ResponseEntity<Asignatura> update(@PathVariable Long id, @RequestBody Asignatura asignatura) {
        Optional<Asignatura> asignaturaExistente = asignaturaService.findById(id);
        if (asignaturaExistente.isPresent()) {
            asignatura.setId(id); // Asegurarse de que el ID no cambie
            Asignatura asignaturaActualizada = asignaturaService.save(asignatura);
            return new ResponseEntity<>(asignaturaActualizada, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Eliminar una asignatura por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        Optional<Asignatura> asignaturaExistente = asignaturaService.findById(id);
        if (asignaturaExistente.isPresent()) {
            asignaturaService.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
