package com.github.keyladayanaji.ms.pedidos.repositories;

import com.github.keyladayanaji.ms.pedidos.entities.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
