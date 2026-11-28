package com.escuelamusica.doremi.Controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.escuelamusica.doremi.Entities.Clase;
import com.escuelamusica.doremi.Services.ClaseService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/clases")
public class ClaseController {

    @Autowired
    private ClaseService claseService;

    @GetMapping 
    public List<Clase> getAllClases() {
        return claseService.getClases();
    }

    @GetMapping("/{id}") 
    public Clase getClaseById(@PathVariable Integer id) {
        return claseService.getClaseById(id);
    }

    @PostMapping 
    public Clase createClase(
            @RequestParam(required = false) Integer idAula,
            @RequestParam(required = false) Integer idProfesor,
            @RequestBody Clase clase) {
        return claseService.saveClase(idAula, idProfesor, clase);
    }

    @PutMapping("/{id}") 
    public Clase updateClase(
            @PathVariable Integer id,
            @RequestParam(required = false) Integer idAula,
            @RequestParam(required = false) Integer idProfesor,
            @RequestBody Clase clase) {
        return claseService.updateClase(id, idAula, idProfesor, clase);
    }

    @DeleteMapping("/{id}")
    public void deleteClase(@PathVariable Integer id) {
        claseService.deleteClase(id);
    }
}
