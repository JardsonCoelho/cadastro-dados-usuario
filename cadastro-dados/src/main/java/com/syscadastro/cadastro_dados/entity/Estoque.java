package com.syscadastro.cadastro_dados.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "estoques")
public class Estoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    private String variante; // e.g., tamanho, cor

    @Column(nullable = false)
    private Integer quantidadeDisponivel;

    private String localizacao; // prateleira, endereco

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.DISPONIVEL;

    @Column(name = "data_ultima_atualizacao")
    private LocalDateTime dataUltimaAtualizacao = LocalDateTime.now();

    public enum Status {
        DISPONIVEL, EM_ESPERA, EM_SEPARACAO, ESGOTADO
    }
}