package com.escuelamusica.doremi.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.escuelamusica.doremi.Entities.Instrumento;

@Repository 
public interface InstrumentoRepository extends JpaRepository<Instrumento, Integer>{

}
