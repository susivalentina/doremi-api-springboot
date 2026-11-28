package com.escuelamusica.doremi.Repositories;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.escuelamusica.doremi.Entities.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);
}
