package com.github.keyladayanaj.ms.pagamentos.repository;

import com.github.keyladayanaj.ms.pagamentos.entities.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {
}
