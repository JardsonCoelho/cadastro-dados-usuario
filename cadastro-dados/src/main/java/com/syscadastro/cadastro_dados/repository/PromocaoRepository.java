package com.syscadastro.cadastro_dados.repository;

import com.syscadastro.cadastro_dados.entity.Promocao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PromocaoRepository extends JpaRepository<Promocao, Long> {
    List<Promocao> findByAtivo(boolean ativo);

    @Query("SELECT p FROM Promocao p WHERE p.ativo = true AND p.dataInicio <= :now AND p.dataFim >= :now")
    List<Promocao> findActivePromotions(@Param("now") LocalDateTime now);

    Optional<Promocao> findByCodigo(String codigo);
}