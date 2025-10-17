package com.generation.lojagames.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.lojagames.model.Plataforma;
import com.generation.lojagames.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

	List<Produto> findByNomeContainingIgnoreCase(String nome);

	List<Produto> findByCategoriaId(Long categoriaId);

	List<Produto> findByPlataforma(Plataforma plataforma);

	List<Produto> findByPrecoGreaterThan(BigDecimal preco);

	List<Produto> findByPrecoLessThan(BigDecimal preco);

}
