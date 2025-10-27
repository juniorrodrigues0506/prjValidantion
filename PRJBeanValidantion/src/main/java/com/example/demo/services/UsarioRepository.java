package com.example.demo.services;

import com.example.demo.Repository.UsuarioRepository;
import com.example.demo.entities.Usuario;

public class UsarioRepository {
	private final UsuarioRepository usuarioRepository = null;
	public void UsarioService(UsuarioRepository usuarioRepository) {
		UsuarioRepository usarioRepository;
		this.usuarioRepository = usarioRepository;
		
	}

    public Usuario saveUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Usuario getUsuarioById(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public List<Usuario> getAllUsuarios(){
        return usuarioRepository.findAll();
    }
}

