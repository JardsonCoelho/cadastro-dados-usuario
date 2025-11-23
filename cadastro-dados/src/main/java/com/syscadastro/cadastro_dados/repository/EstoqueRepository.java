package com.syscadastro.cadastro_dados.repository;

import com.syscadastro.cadastro_dados.entity.Estoque;
import com.syscadastro.cadastro_dados.entity.Produto;
import com.syscadastro.cadastro_dados.entity.Estoque.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EstoqueRepository extends JpaRepository<Estoque, Long> {
    List<Estoque> findByProduto(Produto produto);
    List<Estoque> findByStatus(Status status);
    List<Estoque> findByProdutoAndVariante(Produto produto, String variante);
}