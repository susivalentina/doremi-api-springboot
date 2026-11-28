package com.escuelamusica.doremi.Controllers;

import com.escuelamusica.doremi.Entities.Estudiante;
import com.escuelamusica.doremi.Services.EstudianteService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    @GetMapping
    public List<Estudiante> getAllEstudiantes() {
        return estudianteService.getEstudiantes();
    }

    @GetMapping("/{id}")
    public Estudiante getEstudianteById(@PathVariable Integer id) {
        return estudianteService.getEstudianteById(id);
    }

    // para crear un estudiante nuevo
    @PostMapping
    public Estudiante createEstudiante(
            @RequestParam(required = false) Integer idProfesor,
            @RequestParam(required = false) Integer idAula,
            @RequestParam(required = false) Integer idClase,
            @RequestBody Estudiante estudiante) {
        return estudianteService.saveEstudiante(idProfesor, idAula, idClase, estudiante);
    }

    // para actualizar un estudiante existente por su id
    @PutMapping("/{id}")
    public Estudiante updateEstudiante(
            @PathVariable Integer id,
            @RequestParam(required = false) Integer idProfesor,
            @RequestParam(required = false) Integer idAula,
            @RequestParam(required = false) Integer idClase,
            @RequestBody Estudiante estudianteDatos) {
        return estudianteService.updateEstudiante(id, idProfesor, idAula, idClase, estudianteDatos);
    }

    @DeleteMapping("/{id}")
    public void deleteEstudiante(@PathVariable Integer id) {
        estudianteService.deleteEstudiante(id);
    }
}
