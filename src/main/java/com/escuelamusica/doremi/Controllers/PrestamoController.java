package com.escuelamusica.doremi.Controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.escuelamusica.doremi.Entities.Prestamo;
import com.escuelamusica.doremi.Services.PrestamoService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@SecurityRequirement(name = "bearerAuth")
@RestController 
@RequestMapping("/api/prestamos")
public class PrestamoController {

    @Autowired 
    private PrestamoService prestamoService;

    @GetMapping
    public List<Prestamo> getAllPrestamos() {
        return prestamoService.getPrestamos();
    }

    @GetMapping("/{id}")
    public Prestamo getPrestamoById(@PathVariable Integer id) {
        return prestamoService.getPrestamoById(id);
    }

    @PostMapping
    public Prestamo createPrestamo(
            @RequestParam(required = false) Integer idEstudiante,
            @RequestParam(required = false) Integer idProfesor,
            @RequestParam Integer idInstrumento,
            @RequestBody Prestamo prestamo) {
        return prestamoService.savePrestamo(idEstudiante, idProfesor, idInstrumento, prestamo);
    }

    @PutMapping("/{id}")
    public Prestamo updatePrestamo(
            @PathVariable Integer id,
            @RequestParam(required = false) Integer idEstudiante,
            @RequestParam(required = false) Integer idProfesor,
            @RequestParam(required = false) Integer idInstrumento,
            @RequestBody Prestamo prestamo) {
        return prestamoService.updatePrestamo(id, idEstudiante, idProfesor, idInstrumento, prestamo);
    }

    @DeleteMapping("/{id}")
    public void deletePrestamo(@PathVariable Integer id) {
        prestamoService.deletePrestamo(id);
    }
}
