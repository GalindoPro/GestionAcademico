package gestion_academica_db.demo.controller;

import gestion_academica_db.demo.entity.Estudiante;
import gestion_academica_db.demo.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService service;

    @GetMapping
    public List<Estudiante> obtenerTodos() {
        return service.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerPorId(@PathVariable Long id) {
        Optional<Estudiante> estudiante = service.obtenerPorId(id);
        return estudiante.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Estudiante crear(@RequestBody Estudiante estudiante) {
        return service.crear(estudiante);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(@PathVariable Long id, @RequestBody Estudiante datos) {
        Optional<Estudiante> existente = service.obtenerPorId(id);
        if (existente.isPresent()) {
            Estudiante actualizado = existente.get();
            actualizado.setNombre(datos.getNombre());
            actualizado.setApellido(datos.getApellido());
            actualizado.setEmail(datos.getEmail());
            actualizado.setFechaNacimiento(datos.getFechaNacimiento());
            actualizado.setCarrera(datos.getCarrera());
            actualizado.setIdEstudiante(datos.getIdEstudiante());
            return ResponseEntity.ok(service.crear(actualizado));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (service.obtenerPorId(id).isPresent()) {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}