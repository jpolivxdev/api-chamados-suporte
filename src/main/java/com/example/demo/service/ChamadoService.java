package com.example.demo.service;

import com.example.demo.entity.Chamado;
import com.example.demo.enums.StatusChamado;
import com.example.demo.repository.ChamadoRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChamadoService {

    @Autowired
    private ChamadoRepository repository;

    public Chamado salvar(Chamado chamado) {

        if (chamado.getStatus() == null) {
            chamado.setStatus(StatusChamado.ABERTO);
        }

        if (chamado.getDataAbertura() == null) {
            chamado.setDataAbertura(LocalDateTime.now());
        }

        return repository.save(chamado);
    }

    public List<Chamado> listar() {
        return repository.findAll();
    }

    public Optional<Chamado> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Chamado atualizar(Long id, Chamado novo) {

        Chamado chamado =
                repository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Chamado não encontrado"));

        chamado.setTitulo(novo.getTitulo());
        chamado.setDescricao(novo.getDescricao());
        chamado.setStatus(novo.getStatus());
        chamado.setPrioridade(novo.getPrioridade());
        chamado.setCategoria(novo.getCategoria());

        if (novo.getStatus() == StatusChamado.FINALIZADO) {
            chamado.setDataFechamento(LocalDateTime.now());
        }

        return repository.save(chamado);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    public List<Chamado> listarPorStatus(StatusChamado status) {
        return repository.findByStatus(status);
    }

    public List<Chamado> listarPorCategoria(Long categoriaId) {
        return repository.findByCategoriaId(categoriaId);
    }
}