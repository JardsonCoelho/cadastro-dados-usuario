package com.syscadastro.cadastro_dados.repository;

import com.syscadastro.cadastro_dados.entity.Carrinho;
import com.syscadastro.cadastro_dados.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CarrinhoRepository extends JpaRepository<Carrinho, Long> {
    Optional<Carrinho> findByCliente(Cliente cliente);
}