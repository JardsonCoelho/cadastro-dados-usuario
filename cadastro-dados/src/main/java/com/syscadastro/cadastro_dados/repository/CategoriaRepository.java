package com.syscadastro.cadastro_dados.repository;

import com.syscadastro.cadastro_dados.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    List<Categoria> findByCategoriaPaiIsNull(); // Root categories
    List<Categoria> findByCategoriaPai(Categoria categoriaPai);
}