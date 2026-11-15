package com.escuelamusica.doremi.Services;

import com.escuelamusica.doremi.Entities.Instrumento;
import com.escuelamusica.doremi.Repositories.InstrumentoRepository;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstrumentoService {

    @Autowired
    private InstrumentoRepository instrumentoRepository;

    @Transactional(readOnly = true)
    public List<Instrumento> getInstrumentos() {
        return instrumentoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Instrumento getInstrumentoById(Integer id) {
        return instrumentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instrumento no encontrado con ID: " + id));
    }

    @Transactional
    public Instrumento saveInstrumento(Instrumento instrumento) {
        return instrumentoRepository.save(instrumento);
    }

    @Transactional
    public Instrumento updateInstrumento(Integer id, Instrumento instrumentoDatos) {
        Instrumento instrumentoExistente = instrumentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instrumento no encontrado con ID: " + id));

        instrumentoExistente.setNombre(instrumentoDatos.getNombre());
        instrumentoExistente.setTipo(instrumentoDatos.getTipo());
        instrumentoExistente.setEstado(instrumentoDatos.getEstado());
        instrumentoExistente.setCantidad(instrumentoDatos.getCantidad());

        return instrumentoRepository.save(instrumentoExistente);
    }

    @Transactional
    public void deleteInstrumento(Integer id) {
        if (!instrumentoRepository.existsById(id)) {
            throw new RuntimeException("El instrumento con ID " + id + " no existe.");
        }
        instrumentoRepository.deleteById(id);
    }
}