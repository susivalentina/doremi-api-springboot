package com.escuelamusica.doremi.Controllers;

import com.escuelamusica.doremi.Entities.Aula;
import com.escuelamusica.doremi.Services.AulaService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/aulas")
public class AulaController {

    @Autowired
    private AulaService aulaService;

    @GetMapping
    public List<Aula> getAllAulas() {
        return aulaService.getAulas();
    }

    @GetMapping("/{id}")
    public Aula getAulaById(@PathVariable Integer id) {
        return aulaService.getAulaById(id);
    }

    @PostMapping
    public Aula createAula(@RequestBody Aula aula) {
        return aulaService.saveAula(aula);
    }

    @PutMapping("/{id}")
    public Aula updateAula(@PathVariable Integer id, @RequestBody Aula aula) {
        return aulaService.updateAula(id, aula);
    }

    @DeleteMapping("/{id}")
    public void deleteAula(@PathVariable Integer id) {
        aulaService.deleteAula(id);
    }
}
