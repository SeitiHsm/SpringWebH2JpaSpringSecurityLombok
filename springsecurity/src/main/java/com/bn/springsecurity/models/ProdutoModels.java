package com.bn.springsecurity.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ProdutoModels {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private int preco;
}
