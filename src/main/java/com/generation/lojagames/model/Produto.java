package com.generation.lojagames.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_produtos") // CREATE TABLE tb_produtos
public class Produto {
	
	@Id // PRIMARY KEY (id)
	@GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT
	private Long id;

	@Column(length = 100) // DEFINE O TAMANHO DA COLUNA
	@NotBlank(message = "O atributo nome é obrigatório!") // NOT NULL)
	@Size(min = 5, max = 100, message = "O atributo nome deve conter no mínimo 05 e no máximo 100 caracteres")
	private String nome;

	@Column(length = 1000) // DEFINE O TAMANHO DA COLUNA
	@NotBlank(message = "O atributo descrição é obrigatório!") // NOT NULL)
	@Size(min = 10, max = 1000, message = "O atributo descrição deve conter no mínimo 10 e no máximo 1000 caracteres")
	private String descricao;

	@Column(precision = 10, scale = 2)
	@NotNull(message = "O atributo preço é obrigatório!")
	private BigDecimal preco;
	
	// Estoque 
    @NotNull @Min(0)
    private Integer estoque;// DISPONÍVEL SE > 0

    @Enumerated(EnumType.STRING)
    @NotNull
    private CondicaoProduto condicao;// NOVO, LACRADO, USADO
    
    @Enumerated(EnumType.STRING)
    @NotNull
    private Plataforma plataforma;// PC, PS5, XBOX, SWITCH, VR, OUTROS

    private Integer garantiaMeses;// EX: 12

    @Column(length = 1000)
    private String imagemUrl; // LINK DO IMAGEKIT
    
//Relacionamento com Categoria (Many to One)    

	@ManyToOne
	@JsonIgnoreProperties("produtos")
	private Categoria categoria;


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getDescricao() {
		return descricao;
	}


	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}


	public BigDecimal getPreco() {
		return preco;
	}


	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}


	public Integer getEstoque() {
		return estoque;
	}


	public void setEstoque(Integer estoque) {
		this.estoque = estoque;
	}


	public CondicaoProduto getCondicao() {
		return condicao;
	}


	public void setCondicao(CondicaoProduto condicao) {
		this.condicao = condicao;
	}


	public Plataforma getPlataforma() {
		return plataforma;
	}


	public void setPlataforma(Plataforma plataforma) {
		this.plataforma = plataforma;
	}


	public Integer getGarantiaMeses() {
		return garantiaMeses;
	}


	public void setGarantiaMeses(Integer garantiaMeses) {
		this.garantiaMeses = garantiaMeses;
	}


	public Categoria getCategoria() {
		return categoria;
	}


	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}


	public String getImagemUrl() {
		return imagemUrl;
	}


	public void setImagemUrl(String imagemUrl) {
		this.imagemUrl = imagemUrl;
	}
	

}
