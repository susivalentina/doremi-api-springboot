package com.escuelamusica.doremi.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.escuelamusica.doremi.Entities.Clase;

@Repository 
public interface ClaseRepository extends JpaRepository<Clase, Integer>{
    
}
