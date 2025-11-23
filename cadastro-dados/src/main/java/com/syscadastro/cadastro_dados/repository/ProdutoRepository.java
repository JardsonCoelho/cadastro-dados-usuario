package com.syscadastro.cadastro_dados.repository;

import com.syscadastro.cadastro_dados.entity.Produto;
import com.syscadastro.cadastro_dados.entity.Categoria;
import com.syscadastro.cadastro_dados.entity.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    List<Produto> findByCategoria(Categoria categoria);
    List<Produto> findByMarca(Marca marca);
    List<Produto> findByTituloContainingIgnoreCase(String titulo);

    @Query("SELECT p FROM Produto p WHERE LOWER(p.titulo) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(p.descricao) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Produto> searchByKeyword(@Param("keyword") String keyword);
}