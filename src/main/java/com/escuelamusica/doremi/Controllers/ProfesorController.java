package com.escuelamusica.doremi.Controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.escuelamusica.doremi.Entities.Profesor;
import com.escuelamusica.doremi.Services.ProfesorService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@SecurityRequirement(name = "bearerAuth")
@RestController 
@RequestMapping("/api/profesores")
public class ProfesorController {

    @Autowired 
    private ProfesorService profesorService;

    @GetMapping
    public List<Profesor> getAllProfesores() {
        return profesorService.getProfesores();
    }

    @GetMapping("/{id}")
    public Profesor getProfesorById(@PathVariable Integer id) {
        return profesorService.getProfesorById(id);
    }

    @PostMapping
    public Profesor createProfesor(@RequestBody Profesor profesor) {
        return profesorService.saveProfesor(profesor);
    }

    @PutMapping("/{id}")
    public Profesor updateProfesor(@PathVariable Integer id, @RequestBody Profesor profesor) {
        return profesorService.updateProfesor(id, profesor);
    }

    @DeleteMapping("/{id}")
    public void deleteProfesor(@PathVariable Integer id) {
        profesorService.deleteProfesor(id);
    }
}