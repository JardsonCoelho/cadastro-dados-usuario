package com.syscadastro.cadastro_dados.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo; // SEO-optimized title

    @Column(length = 1000)
    private String descricao;

    @Column(nullable = false)
    private BigDecimal preco;

    private String material;
    private String dimensoes; // alt. x larg. x prof.
    private BigDecimal peso;
    private String cor;
    private String voltagem;

    @Column(length = 2000)
    private String beneficios; // Benefits for the customer

    @Column(length = 2000)
    private String diferenciais; // Unique selling points

    private String garantia;
    private String informacoesFrete;

    @ElementCollection
    @CollectionTable(name = "produto_imagens", joinColumns = @JoinColumn(name = "produto_id"))
    @Column(name = "url_imagem")
    private List<String> imagensUrls;

    private String videoUrl;

    @ElementCollection
    @CollectionTable(name = "produto_avaliacoes", joinColumns = @JoinColumn(name = "produto_id"))
    @Column(name = "avaliacao")
    private List<String> avaliacoes; // Testimonials and reviews

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private Marca marca;

    @ManyToOne
    @JoinColumn(name = "fornecedor_id")
    private Fornecedor fornecedor;

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Estoque> estoques;

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ItemCarrinho> itensCarrinho;

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ItemPedido> itensPedido;
}