package com.escuelamusica.doremi.Services;

import com.escuelamusica.doremi.Entities.Estudiante;
import com.escuelamusica.doremi.Entities.Instrumento;
import com.escuelamusica.doremi.Entities.Prestamo;
import com.escuelamusica.doremi.Entities.Profesor;
import com.escuelamusica.doremi.Repositories.EstudianteRepository;
import com.escuelamusica.doremi.Repositories.InstrumentoRepository;
import com.escuelamusica.doremi.Repositories.PrestamoRepository;
import com.escuelamusica.doremi.Repositories.ProfesorRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepository;

    @Autowired 
    private EstudianteRepository estudianteRepository;

    @Autowired 
    private ProfesorRepository profesorRepository;

    @Autowired 
    private InstrumentoRepository instrumentoRepository;

    @Transactional(readOnly = true)
    public List<Prestamo> getPrestamos() {
        return prestamoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Prestamo getPrestamoById(Integer id) {
        return prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado con ID: " + id));
    }

    @Transactional 
    public Prestamo savePrestamo(Integer idEstudiante, Integer idProfesor, Integer idInstrumento, Prestamo newPrestamo) {
        Instrumento instrumento = instrumentoRepository.findById(idInstrumento)
                .orElseThrow(() -> new RuntimeException("Instrumento no encontrado"));
        newPrestamo.setInstrumento(instrumento);

        if (idEstudiante != null) {
            Estudiante estudiante = estudianteRepository.findById(idEstudiante)
                    .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
            newPrestamo.setEstudiante(estudiante);
        }

        if (idProfesor != null) {
            Profesor profesor = profesorRepository.findById(idProfesor)
                    .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
            newPrestamo.setProfesor(profesor);
        }

        if (newPrestamo.getEstado() == null) {
            newPrestamo.setEstado("ACTIVO");
        }

        return prestamoRepository.save(newPrestamo);
    }

    @Transactional
    public Prestamo updatePrestamo(Integer id, Integer idEstudiante, Integer idProfesor, Integer idInstrumento, Prestamo prestamoDatos) {
        Prestamo prestamoExistente = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado con ID: " + id));

        prestamoExistente.setFechaPrestamo(prestamoDatos.getFechaPrestamo());
        prestamoExistente.setFechaDevolucion(prestamoDatos.getFechaDevolucion());
        prestamoExistente.setEstado(prestamoDatos.getEstado());

        if (idInstrumento != null) {
            Instrumento instrumento = instrumentoRepository.findById(idInstrumento)
                    .orElseThrow(() -> new RuntimeException("Instrumento no encontrado"));
            prestamoExistente.setInstrumento(instrumento);
        }

        if (idEstudiante != null) {
            Estudiante estudiante = estudianteRepository.findById(idEstudiante)
                    .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
            prestamoExistente.setEstudiante(estudiante);
        } else {
            prestamoExistente.setEstudiante(null);
        }

        if (idProfesor != null) {
            Profesor profesor = profesorRepository.findById(idProfesor)
                    .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
            prestamoExistente.setProfesor(profesor);
        } else {
            prestamoExistente.setProfesor(null);
        }

        return prestamoRepository.save(prestamoExistente);
    }

    @Transactional
    public void deletePrestamo(Integer id) {
        if (!prestamoRepository.existsById(id)) {
            throw new RuntimeException("El préstamo con ID " + id + " no existe.");
        }
        prestamoRepository.deleteById(id);
    }
}