package com.example.demo.repository;

import com.example.demo.entity.RespostaChamado;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RespostaChamadoRepository
        extends JpaRepository<RespostaChamado, Long> {

    List<RespostaChamado> findByChamadoId(Long chamadoId);
}