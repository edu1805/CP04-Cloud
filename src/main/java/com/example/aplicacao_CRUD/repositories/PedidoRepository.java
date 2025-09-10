package com.example.aplicacao_CRUD.repositories;

import com.example.aplicacao_CRUD.domain.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
