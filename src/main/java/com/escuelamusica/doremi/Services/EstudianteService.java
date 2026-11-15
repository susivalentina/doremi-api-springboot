package com.escuelamusica.doremi.Services;

import com.escuelamusica.doremi.Entities.Aula;
import com.escuelamusica.doremi.Entities.Clase;
import com.escuelamusica.doremi.Entities.Estudiante;
import com.escuelamusica.doremi.Entities.Profesor;
import com.escuelamusica.doremi.Repositories.AulaRepository;
import com.escuelamusica.doremi.Repositories.ClaseRepository;
import com.escuelamusica.doremi.Repositories.EstudianteRepository;
import com.escuelamusica.doremi.Repositories.ProfesorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private ProfesorRepository profesorRepository;

    @Autowired
    private AulaRepository aulaRepository;

    @Autowired
    private ClaseRepository claseRepository;

    @Transactional(readOnly = true)
    public List<Estudiante> getEstudiantes() {
        return estudianteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Estudiante getEstudianteById(Integer idEstudiante) {
        return estudianteRepository.findById(idEstudiante).orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + idEstudiante));
    }

    @Transactional
    public Estudiante saveEstudiante(Integer idProfesor, Integer idAula, Integer idClase, Estudiante nuevoEstudiante) {
        
        // Asignar Profesor si se envía el ID
        if (idProfesor != null) {
            Profesor profesor = profesorRepository.findById(idProfesor).orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
            nuevoEstudiante.setProfesor(profesor);
        }
        if (idAula != null) {
            Aula aula = aulaRepository.findById(idAula)
                    .orElseThrow(() -> new RuntimeException("Aula no encontrada"));
            nuevoEstudiante.setAula(aula);
        }
        if (idClase != null) {
            Clase clase = claseRepository.findById(idClase)
                    .orElseThrow(() -> new RuntimeException("Clase no encontrada"));
            nuevoEstudiante.setClase(clase);
        }
        return estudianteRepository.save(nuevoEstudiante);
    }

    @Transactional
    public Estudiante updateEstudiante(Integer idEstudiante, Integer idProfesor, Integer idAula, Integer idClase, Estudiante estudianteDatos) {
        Estudiante estudianteExistente = estudianteRepository.findById(idEstudiante).orElseThrow(() -> new RuntimeException("Estudiante no existe"));
        estudianteExistente.setNombre(estudianteDatos.getNombre());
        estudianteExistente.setApellido(estudianteDatos.getApellido());
        estudianteExistente.setTelefono(estudianteDatos.getTelefono());
        estudianteExistente.setCorreo(estudianteDatos.getCorreo());
        estudianteExistente.setEstado(estudianteDatos.getEstado());

        if (idProfesor != null) {
            Profesor prof = profesorRepository.findById(idProfesor).orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
            estudianteExistente.setProfesor(prof);
        }
        if (idAula != null) {
            Aula au = aulaRepository.findById(idAula).orElseThrow(() -> new RuntimeException("Aula no encontrada"));
            estudianteExistente.setAula(au);
        }
        if (idClase != null) {
            Clase cl = claseRepository.findById(idClase).orElseThrow(() -> new RuntimeException("Clase no encontrada"));
            estudianteExistente.setClase(cl);
        }
        return estudianteRepository.save(estudianteExistente);
    }

    @Transactional
    public void deleteEstudiante(Integer idEstudiante) {
        if (!estudianteRepository.existsById(idEstudiante)) {
            throw new RuntimeException("El estudiante con ID " + idEstudiante + " no existe.");
        }
        estudianteRepository.deleteById(idEstudiante);
    }
}
