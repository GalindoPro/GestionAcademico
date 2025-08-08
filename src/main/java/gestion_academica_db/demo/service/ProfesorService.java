package gestion_academica_db.demo.service;

import gestion_academica_db.demo.entity.Profesor;
import gestion_academica_db.demo.repository.ProfesorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesorService {

    @Autowired
    private ProfesorRepository repository;

    public Profesor crear(Profesor profesor) {
        return repository.save(profesor);
    }

    public List<Profesor> obtenerTodos() {
        return repository.findAll();
    }

    public Optional<Profesor> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public Profesor actualizar(Long id, Profesor nuevo) {
        nuevo.setId(id);
        return repository.save(nuevo);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}