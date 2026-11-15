package com.escuelamusica.doremi.Services;

import com.escuelamusica.doremi.Entities.Profesor;
import com.escuelamusica.doremi.Repositories.ProfesorRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProfesorService {

    @Autowired
    private ProfesorRepository profesorRepository;

    @Transactional(readOnly = true)
    public List<Profesor> getProfesores() {
        return profesorRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Profesor getProfesorById(Integer id) {
        return profesorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + id));
    }

    @Transactional
    public Profesor saveProfesor(Profesor profesor) {
        if (profesorRepository.findByDocumento(profesor.getDocumento()).isPresent()) {
            throw new RuntimeException("Ya existe un profesor registrado con el número de documento: " + profesor.getDocumento());
        }
        if (profesor.getEstado() == null) {
            profesor.setEstado("ACTIVO");
        }
        return profesorRepository.save(profesor);
    }

    @Transactional
    public Profesor updateProfesor(Integer id, Profesor profesorDatos) {
        Profesor profesorExistente = profesorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + id));

        profesorExistente.setNombre(profesorDatos.getNombre());
        profesorExistente.setApellido(profesorDatos.getApellido());
        profesorExistente.setEspecialidad(profesorDatos.getEspecialidad());
        profesorExistente.setTelefono(profesorDatos.getTelefono());
        profesorExistente.setCorreo(profesorDatos.getCorreo());
        profesorExistente.setEstado(profesorDatos.getEstado());

        return profesorRepository.save(profesorExistente);
    }

    @Transactional
    public void deleteProfesor(Integer id) {
        if (!profesorRepository.existsById(id)) {
            throw new RuntimeException("El profesor con ID " + id + " no existe.");
        }
        profesorRepository.deleteById(id);
    }
}