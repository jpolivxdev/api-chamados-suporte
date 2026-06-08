package com.example.demo.repository;

import com.example.demo.entity.Chamado;
import com.example.demo.entity.Usuario;
import com.example.demo.enums.StatusChamado;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

    List<Chamado> findByUsuario(Usuario usuario);

    List<Chamado> findByStatus(StatusChamado status);

    List<Chamado> findByCategoriaId(Long categoriaId);
}