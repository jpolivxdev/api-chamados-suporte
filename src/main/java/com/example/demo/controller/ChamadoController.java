package com.example.demo.controller;

import com.example.demo.entity.Chamado;
import com.example.demo.enums.StatusChamado;
import com.example.demo.service.ChamadoService;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    @Autowired
    private ChamadoService service;

    @PostMapping
    public Chamado salvar(@RequestBody Chamado chamado) {
        return service.salvar(chamado);
    }

    @GetMapping
    public List<Chamado> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Optional<Chamado> buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Chamado atualizar(
            @PathVariable Long id,
            @RequestBody Chamado chamado) {

        return service.atualizar(id, chamado);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }

    @GetMapping("/status/{status}")
    public List<Chamado> listarPorStatus(
            @PathVariable StatusChamado status) {

        return service.listarPorStatus(status);
    }

    @GetMapping("/categoria/{id}")
    public List<Chamado> listarPorCategoria(
            @PathVariable Long id) {

        return service.listarPorCategoria(id);
    }
}