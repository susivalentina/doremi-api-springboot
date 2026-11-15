package com.escuelamusica.doremi.Services;

import com.escuelamusica.doremi.Entities.Aula;
import com.escuelamusica.doremi.Repositories.AulaRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AulaService {

    @Autowired
    private AulaRepository aulaRepository;

    @Transactional(readOnly = true)
    public List<Aula> getAulas() {
        return aulaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Aula getAulaById(Integer id) {
        return aulaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aula no encontrada con el ID: " + id));
    }

    @Transactional
    public Aula saveAula(Aula newAula) {
        return aulaRepository.save(newAula);
    }

    @Transactional 
    public Aula updateAula(Integer idAula, Aula aulaDatos) {
        Aula aulaExistente = aulaRepository.findById(idAula)
                .orElseThrow(() -> new RuntimeException("Aula no encontrada con el ID: " + idAula));
        
        aulaExistente.setNombre(aulaDatos.getNombre());
        aulaExistente.setCapacidad(aulaDatos.getCapacidad());

        return aulaRepository.save(aulaExistente);
    }

    @Transactional 
    public void deleteAula(Integer idAula) {
        if (!aulaRepository.existsById(idAula)) {
            throw new RuntimeException("No se puede eliminar el aula. El aula con ID " + idAula + " no existe.");
        }
        aulaRepository.deleteById(idAula);
    }
}
