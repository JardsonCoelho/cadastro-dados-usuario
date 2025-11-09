package com.syscadastro.cadastro_dados.infraestrutura.entitys;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "dados")
@Entity
@AllArgsConstructor
public class Dados {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "name")
    private String nome;





}
