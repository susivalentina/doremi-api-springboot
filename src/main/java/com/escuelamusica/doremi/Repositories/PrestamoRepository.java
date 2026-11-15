package com.escuelamusica.doremi.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.escuelamusica.doremi.Entities.Prestamo;

@Repository 
public interface PrestamoRepository extends JpaRepository<Prestamo, Integer> {

}
