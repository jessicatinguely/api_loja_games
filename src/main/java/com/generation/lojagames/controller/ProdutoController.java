package com.generation.lojagames.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.generation.lojagames.model.Plataforma;
import com.generation.lojagames.model.Produto;
import com.generation.lojagames.repository.CategoriaRepository;
import com.generation.lojagames.repository.ProdutoRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/produtos")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ProdutoController {

	@Autowired
	private ProdutoRepository produtoRepository; // Injeção de dependência do repositório

	@Autowired
	private CategoriaRepository categoriaRepository;

	@GetMapping
	public ResponseEntity<List<Produto>> getAll() {
		return ResponseEntity.ok(produtoRepository.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Produto> getById(@PathVariable Long id) {
		return produtoRepository.findById(id).map(resposta -> ResponseEntity.ok(resposta)) // se encontrar o id, retorna
																							// o status OK
				.orElse(ResponseEntity.notFound().build()); // se não encontrar o id, retorna o status 404 (NOT FOUND)
	}

	@GetMapping("/nome/{nome}")
	public ResponseEntity<List<Produto>> getByNome(@PathVariable String nome) {
		List<Produto> lista = produtoRepository.findByNomeContainingIgnoreCase(nome);
		if (lista.isEmpty())
			return ResponseEntity.notFound().build();
		else
			return ResponseEntity.ok(lista);
	}

	@GetMapping("/categoria/{categoriaId}")
	public ResponseEntity<List<Produto>> getByCategoria(@PathVariable Long categoriaId) {
		List<Produto> lista = produtoRepository.findByCategoriaId(categoriaId);
		if (lista.isEmpty())
			return ResponseEntity.notFound().build();
		else
			return ResponseEntity.ok(lista);
	}

	@GetMapping("/plataforma/{plataforma}")
	public ResponseEntity<List<Produto>> getByPlataforma(@PathVariable Plataforma plataforma) {
		List<Produto> lista = produtoRepository.findByPlataforma(plataforma);
		if (lista.isEmpty())
			return ResponseEntity.notFound().build();
		else
			return ResponseEntity.ok(lista);
	}
	
	@GetMapping("/preco_maior/{preco}")
	public ResponseEntity<List<Produto>> getByPrecoMaior(@PathVariable BigDecimal preco) {
	    List<Produto> lista = produtoRepository.findByPrecoGreaterThan(preco);
	    if (lista.isEmpty())
	        return ResponseEntity.notFound().build();
	    else
	        return ResponseEntity.ok(lista);
	}

	@GetMapping("/preco_menor/{preco}")
	public ResponseEntity<List<Produto>> getByPrecoMenor(@PathVariable BigDecimal preco) {
	    List<Produto> lista = produtoRepository.findByPrecoLessThan(preco);
	    if (lista.isEmpty())
	        return ResponseEntity.notFound().build();
	    else
	        return ResponseEntity.ok(lista);
	}

	@PostMapping
	public ResponseEntity<Produto> post(@Valid @RequestBody Produto produto) {
		if (produto.getCategoria() == null || produto.getCategoria().getId() == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria é obrigatória.");
		}

		if (!categoriaRepository.existsById(produto.getCategoria().getId())) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria não existe!");
		}

		produto.setId(null);
		return ResponseEntity.status(HttpStatus.CREATED).body(produtoRepository.save(produto));
	}

	@PutMapping
	public ResponseEntity<Produto> put(@Valid @RequestBody Produto produto) {

		if (produtoRepository.existsById(produto.getId())) { // verifica se o id existe no banco de dados

			if (categoriaRepository.existsById(produto.getCategoria().getId())) { // verifica se a categoria existe no
																					// banco de dados

				return ResponseEntity.status(HttpStatus.OK).body(produtoRepository.save(produto));
				// se encontrar o id e o tema, atualiza a postagem e retorna o status OK
			}

			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria não existe!", null); // se a categoria
																										// não existir,
																										// retorna o
																										// status 400
																										// (BAD REQUEST)
		}

		return ResponseEntity.notFound().build(); // se não encontrar o id do produto, retorna o status 404 (NOT FOUND)
	}

	@ResponseStatus(HttpStatus.NO_CONTENT) // retorna o status 204 (NO CONTENT)
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {

		Optional<Produto> produto = produtoRepository.findById(id);
		// verifica se o id existe no banco de dados e senão existir, retorna um
		// Optional vazio

		if (produto.isEmpty())
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		// se não encontrar o id, retorna o status 404 (NOT FOUND)

		produtoRepository.deleteById(id); // se encontrar o id, deleta o produto

	}

}
