package com.escuelamusica.doremi.Services;

import com.escuelamusica.doremi.Entities.Aula;
import com.escuelamusica.doremi.Entities.Clase;
import com.escuelamusica.doremi.Entities.Profesor;
import com.escuelamusica.doremi.Repositories.AulaRepository;
import com.escuelamusica.doremi.Repositories.ClaseRepository;
import com.escuelamusica.doremi.Repositories.EstudianteRepository;
import com.escuelamusica.doremi.Repositories.ProfesorRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClaseService {

    @Autowired
    private ClaseRepository claseRepository;

    @Autowired 
    private AulaRepository aulaRepository;

    @Autowired 
    private ProfesorRepository profesorRepository;

    @Autowired 
    private EstudianteRepository estudianteRepository;

    @Transactional(readOnly = true)
    public List<Clase> getClases() {
        return claseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Clase getClaseById(Integer idClase) {
        return claseRepository.findById(idClase)
                .orElseThrow(() -> new RuntimeException("Clase no encontrada con el ID: " + idClase));
    }

    @Transactional
    public Clase saveClase(Integer idAula, Integer idProfesor, Clase newClase) {
        if (idAula != null) {
            Aula aula = aulaRepository.findById(idAula)
                    .orElseThrow(() -> new RuntimeException("Aula no encontrada con ID: " + idAula));
            newClase.setAula(aula);
        }
        if (idProfesor != null) {
            Profesor profesor = profesorRepository.findById(idProfesor)
                    .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + idProfesor));
            newClase.setProfesor(profesor);
        }
        if (newClase.getEstadoClase() == null) {
            newClase.setEstadoClase("PROGRAMADA");
        }
        return claseRepository.save(newClase);
    }

    @Transactional
    public Clase updateClase(Integer idClase, Integer idAula, Integer idProfesor, Clase claseDatos) {
        Clase claseExistente = claseRepository.findById(idClase)
                .orElseThrow(() -> new RuntimeException("Clase no encontrada con ID: " + idClase));

        claseExistente.setDiaSemana(claseDatos.getDiaSemana());
        claseExistente.setEstadoClase(claseDatos.getEstadoClase());
        claseExistente.setHoraInicio(claseDatos.getHoraInicio());
        claseExistente.setHoraFin(claseDatos.getHoraFin());

        if (idAula != null) {
            Aula aula = aulaRepository.findById(idAula)
                    .orElseThrow(() -> new RuntimeException("Aula no encontrada"));
            claseExistente.setAula(aula);
        }
        if (idProfesor != null) {
            Profesor profesor = profesorRepository.findById(idProfesor)
                    .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
            claseExistente.setProfesor(profesor);
        }

        return claseRepository.save(claseExistente);
    }

    @Transactional
    public void deleteClase(Integer idClase) {
        if (!claseRepository.existsById(idClase)) {
            throw new RuntimeException("La clase con ID " + idClase + " no existe.");
        }
        claseRepository.deleteById(idClase);
    }
}
