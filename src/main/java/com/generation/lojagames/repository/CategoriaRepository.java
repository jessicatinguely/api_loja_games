package com.generation.lojagames.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.lojagames.model.Categoria;

public interface CategoriaRepository extends JpaRepository <Categoria, Long> {
	
	public List<Categoria> findAllByDescricaoContainingIgnoreCase (String descricao);
	
	// SELECT * FROM tb_categorias WHERE descricao LIKE "%descricao%";
	
	public List<Categoria> findByTipoContainingIgnoreCase(String tipo);
}
