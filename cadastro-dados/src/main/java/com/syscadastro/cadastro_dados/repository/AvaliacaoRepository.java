package com.syscadastro.cadastro_dados.repository;

import com.syscadastro.cadastro_dados.entity.Avaliacao;
import com.syscadastro.cadastro_dados.entity.Produto;
import com.syscadastro.cadastro_dados.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Long> {
    List<Avaliacao> findByProduto(Produto produto);
    List<Avaliacao> findByCliente(Cliente cliente);
    List<Avaliacao> findByProdutoAndAprovado(Produto produto, boolean aprovado);
}