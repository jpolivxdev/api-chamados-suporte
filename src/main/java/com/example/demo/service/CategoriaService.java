package com.example.demo.service;

import com.example.demo.entity.Categoria;
import com.example.demo.repository.CategoriaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository;

    public Categoria salvar(Categoria categoria) {
        return repository.save(categoria);
    }

    public List<Categoria> listar() {
        return repository.findAll();
    }

    public Optional<Categoria> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Categoria atualizar(Long id, Categoria nova) {

        Categoria categoria =
                repository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        categoria.setNome(nova.getNome());

        return repository.save(categoria);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}