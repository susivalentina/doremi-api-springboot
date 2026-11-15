package com.escuelamusica.doremi.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.escuelamusica.doremi.Entities.Pago;

@Repository 
public interface PagoRepository extends JpaRepository<Pago, Integer> {

}
