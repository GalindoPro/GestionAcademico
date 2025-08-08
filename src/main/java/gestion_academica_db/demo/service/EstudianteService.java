package gestion_academica_db.demo.service;

import gestion_academica_db.demo.entity.Estudiante;
import gestion_academica_db.demo.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository repository;

    public List<Estudiante> obtenerTodos() {
        return repository.findAll();
    }

    public Optional<Estudiante> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public Estudiante crear(Estudiante estudiante) {
        return repository.save(estudiante);
    }

    public Estudiante actualizar(Long id, Estudiante nuevo) {
        nuevo.setId(id);
        return repository.save(nuevo);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}