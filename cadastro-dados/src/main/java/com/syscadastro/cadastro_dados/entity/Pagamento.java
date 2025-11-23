package com.syscadastro.cadastro_dados.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pagamentos")
public class Pagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Metodo metodo;

    @Column(nullable = false)
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.PENDENTE;

    @Column(name = "data_pagamento")
    private LocalDateTime dataPagamento;

    private String transactionId; // From Stripe or other gateway

    private String detalhes; // JSON for additional info

    public enum Metodo {
        CARTAO_CREDITO, CARTAO_DEBITO, PIX, BOLETO, PAYPAL
    }

    public enum Status {
        PENDENTE, APROVADO, RECUSADO, CANCELADO, REEMBOLSADO
    }
}