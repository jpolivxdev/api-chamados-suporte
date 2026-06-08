package com.example.demo.service;

import com.example.demo.entity.Usuario;
import com.example.demo.repository.UsuarioRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario salvar(Usuario usuario) {

        if (usuario.getNome() == null || usuario.getNome().isBlank()) {
            throw new RuntimeException("Nome obrigatório");
        }

        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new RuntimeException("Email obrigatório");
        }

        if (usuario.getSenha() == null || usuario.getSenha().isBlank()) {
            throw new RuntimeException("Senha obrigatória");
        }

        if (usuario.getPerfil() == null) {
            throw new RuntimeException("Perfil obrigatório");
        }

        if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
            throw new RuntimeException("Email já cadastrado");
        }

        usuario.setSenha(
                passwordEncoder.encode(usuario.getSenha())
        );

        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public Usuario atualizar(Long id, Usuario novo) {

        Usuario usuario =
                usuarioRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (novo.getNome() == null || novo.getNome().isBlank()) {
            throw new RuntimeException("Nome obrigatório");
        }

        if (novo.getEmail() == null || novo.getEmail().isBlank()) {
            throw new RuntimeException("Email obrigatório");
        }

        if (novo.getSenha() == null || novo.getSenha().isBlank()) {
            throw new RuntimeException("Senha obrigatória");
        }

        usuario.setNome(novo.getNome());
        usuario.setEmail(novo.getEmail());

        usuario.setSenha(
                passwordEncoder.encode(novo.getSenha())
        );

        usuario.setPerfil(novo.getPerfil());
        usuario.setAtivo(novo.getAtivo());

        return usuarioRepository.save(usuario);
    }

    public void excluir(Long id) {
        usuarioRepository.deleteById(id);
    }
}