package com.testando.programademo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.testando.programademo.ProdutoService;
import com.testando.programademo.dto.ProdutoDTO;
import com.testando.programademo.entities.Produto;

@RestController //define que 
@RequestMapping("/api/produto")
public class ProdutoController {



	@Autowired
	ProdutoService prodService;


	@PostMapping("/salvar")
	public ResponseEntity<Produto> salvar(@RequestBody Produto prod) {
		Produto prodSalvo = prodService.salvarProduto(prod);
		return ResponseEntity.ok(prodSalvo);
	}

	@GetMapping("/mostrar/{id}")
	public ResponseEntity<ProdutoDTO> exibirProduto(@PathVariable Long id) {
		ProdutoDTO prod = prodService.exibirProdutoDTO(id);
		if (prod != null) {
			return ResponseEntity.ok(prod);
		} else {
			return ResponseEntity.notFound().build();
		}

	}

	@DeleteMapping("/deletar/{id}")
	public ResponseEntity<?> DeletarProduto(@PathVariable Long id) {
		prodService.deletarProduto(id);
		return ResponseEntity.ok().build();
	}

	@GetMapping("/ListarTodos")
	public ResponseEntity<List<ProdutoDTO>> ListarTodos(){
		List<ProdutoDTO> listaDto =  prodService.listarTodosProdutos();
		 return ResponseEntity.ok(listaDto);
	}
	
	@PutMapping("/editar/{id}")
	public ResponseEntity<Produto> editarProduto(@PathVariable Long id, @RequestBody ProdutoDTO prod){
			prodService.editarProduto(id ,prod);
			return ResponseEntity.ok().build();
			
	}
}
