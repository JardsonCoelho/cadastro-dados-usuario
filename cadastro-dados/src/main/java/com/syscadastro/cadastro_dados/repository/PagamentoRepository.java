package com.syscadastro.cadastro_dados.repository;

import com.syscadastro.cadastro_dados.entity.Pagamento;
import com.syscadastro.cadastro_dados.entity.Pedido;
import com.syscadastro.cadastro_dados.entity.Pagamento.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {
    List<Pagamento> findByPedido(Pedido pedido);
    List<Pagamento> findByStatus(Status status);
}