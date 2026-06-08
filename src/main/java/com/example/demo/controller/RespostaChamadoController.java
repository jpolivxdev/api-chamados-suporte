package com.example.demo.controller;

import com.example.demo.entity.RespostaChamado;
import com.example.demo.service.RespostaChamadoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/respostas")
public class RespostaChamadoController {

    @Autowired
    private RespostaChamadoService service;

    @PostMapping
    public RespostaChamado salvar(
            @RequestBody RespostaChamado resposta) {

        return service.salvar(resposta);
    }

    @GetMapping("/chamado/{id}")
    public List<RespostaChamado> listar(
            @PathVariable Long id) {

        return service.listarPorChamado(id);
    }
}