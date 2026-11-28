package com.escuelamusica.doremi.Controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.escuelamusica.doremi.Entities.Instrumento;
import com.escuelamusica.doremi.Services.InstrumentoService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/instrumentos")
public class InstrumentoController {

    @Autowired
    private InstrumentoService instrumentoService;

    @GetMapping
    public List<Instrumento> getAllInstrumentos() {
        return instrumentoService.getInstrumentos();
    }

    @GetMapping("/{id}")
    public Instrumento getInstrumentoById(@PathVariable Integer id) {
        return instrumentoService.getInstrumentoById(id);
    }

    @PostMapping
    public Instrumento createInstrumento(@RequestBody Instrumento instrumento) {
        return instrumentoService.saveInstrumento(instrumento);
    }

    @PutMapping("/{id}")
    public Instrumento updateInstrumento(@PathVariable Integer id, @RequestBody Instrumento instrumento) {
        return instrumentoService.updateInstrumento(id, instrumento);
    }

    @DeleteMapping("/{id}")
    public void deleteInstrumento(@PathVariable Integer id) {
        instrumentoService.deleteInstrumento(id);
    }
}
