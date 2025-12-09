package com.example.agencia_viagens.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "destino")
public class Destino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String cidade;
    private String pais;
    
    @Column(name = "preco_medio")
    private BigDecimal precoMedio;

    // Construtor vazio
    public Destino() {}

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public BigDecimal getPrecoMedio() { return precoMedio; }
    public void setPrecoMedio(BigDecimal precoMedio) { this.precoMedio = precoMedio; }
}