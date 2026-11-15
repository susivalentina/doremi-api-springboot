package com.escuelamusica.doremi.Services;

import com.escuelamusica.doremi.Entities.Estudiante;
import com.escuelamusica.doremi.Entities.Pago;
import com.escuelamusica.doremi.Repositories.EstudianteRepository;
import com.escuelamusica.doremi.Repositories.PagoRepository;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    @Autowired 
    private EstudianteRepository estudianteRepository;

    @Transactional(readOnly = true)
    public List<Pago> getPagos() {
        return pagoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Pago getPagoById(Integer id) {
        return pagoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pago no encontrado con ID: " + id));
    }

    @Transactional
    public Pago savePagoConEstudiante(Integer estudianteId, Pago nuevoPago) {
        Estudiante estudiante = estudianteRepository.findById(estudianteId)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + estudianteId));
        
        nuevoPago.setEstudiante(estudiante);
        if (nuevoPago.getEstadoCuenta() == null) {
            nuevoPago.setEstadoCuenta("PAGADO");
        }
        return pagoRepository.save(nuevoPago);
    }

    @Transactional
    public Pago updatePago(Integer id, Pago pagoDatos) {
        Pago pagoExistente = pagoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pago no encontrado con ID: " + id));
                
        pagoExistente.setMonto(pagoDatos.getMonto());
        pagoExistente.setMetodo(pagoDatos.getMetodo());
        pagoExistente.setFecha(pagoDatos.getFecha());
        pagoExistente.setEstadoCuenta(pagoDatos.getEstadoCuenta());

        return pagoRepository.save(pagoExistente);
    }

    @Transactional
    public void deletePago(Integer id) {
        if (!pagoRepository.existsById(id)) {
            throw new RuntimeException("El pago con ID " + id + " no existe.");
        }
        pagoRepository.deleteById(id);
    }
}