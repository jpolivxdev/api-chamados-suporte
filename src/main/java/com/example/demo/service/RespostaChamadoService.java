package com.example.demo.service;

import com.example.demo.entity.RespostaChamado;
import com.example.demo.repository.RespostaChamadoRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RespostaChamadoService {

    @Autowired
    private RespostaChamadoRepository repository;

    public RespostaChamado salvar(RespostaChamado resposta) {

        resposta.setDataResposta(LocalDateTime.now());

        return repository.save(resposta);
    }

    public List<RespostaChamado> listarPorChamado(Long chamadoId) {

        return repository.findByChamadoId(chamadoId);
    }
}