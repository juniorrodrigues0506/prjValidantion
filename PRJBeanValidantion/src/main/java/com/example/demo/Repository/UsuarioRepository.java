package com.example.demo.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.emersud.proj.entities.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}