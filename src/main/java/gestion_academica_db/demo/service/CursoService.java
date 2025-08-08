package gestion_academica_db.demo.service;

import gestion_academica_db.demo.entity.Curso;
import gestion_academica_db.demo.entity.Profesor;
import gestion_academica_db.demo.repository.CursoRepository;
import gestion_academica_db.demo.repository.ProfesorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private ProfesorRepository profesorRepository;

    public Curso crear(Curso curso) {
        Long idProfesor = curso.getProfesor().getId();
        Profesor profesor = profesorRepository.findById(idProfesor)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
        curso.setProfesor(profesor);
        return cursoRepository.save(curso);
    }

    public List<Curso> obtenerTodos() {
        return cursoRepository.findAll();
    }

    public Optional<Curso> obtenerPorId(Long id) {
        return cursoRepository.findById(id);
    }

    public Curso actualizar(Long id, Curso nuevo) {
        nuevo.setId(id);
        return cursoRepository.save(nuevo);
    }

    public void eliminar(Long id) {
        cursoRepository.deleteById(id);
    }
}