package com.syscadastro.cadastro_dados.repository;

import com.syscadastro.cadastro_dados.entity.Pedido;
import com.syscadastro.cadastro_dados.entity.Cliente;
import com.syscadastro.cadastro_dados.entity.Pedido.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByCliente(Cliente cliente);
    List<Pedido> findByStatus(Status status);
    List<Pedido> findByClienteOrderByDataPedidoDesc(Cliente cliente);
}