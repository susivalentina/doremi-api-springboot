package com.escuelamusica.doremi.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.escuelamusica.doremi.Entities.Estudiante;

@Repository 
public interface EstudianteRepository extends JpaRepository<Estudiante, Integer> {
    
}
