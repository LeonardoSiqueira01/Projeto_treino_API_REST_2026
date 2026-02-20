package com.testando.programademo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.testando.programademo.dto.ProdutoDTO;
import com.testando.programademo.entities.Produto;
import com.testando.programademo.repository.ProdutoRepository;

@Service
public class ProdutoService {

	@Autowired
	ProdutoRepository repository;

	//POST
	public Produto salvarProduto(Produto prod) {
		Produto produtoSalvo = repository.save(prod);
		System.out.println("Produto salvo - " + produtoSalvo);
		return produtoSalvo;
	}

	//GET
	public ProdutoDTO exibirProdutoDTO(Long id) {
		Produto prod = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Produto não encontrado com o ID = " + id));
		return new ProdutoDTO(prod.getNome(), prod.getDescricao());
	}

	//DELETE
	public void deletarProduto(Long id) {
		Produto prod = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Produto não encontrado com o ID = " + id));
		repository.deleteById(prod.getId());
		System.out.println("Produto com id = " + id + ", foi deletado!");
	}

	//GET
	public List<ProdutoDTO> listarTodosProdutos() {
		List<Produto> lista = new ArrayList<>();
		lista = repository.findAll();
		List<ProdutoDTO> listaDto = new ArrayList<>();

		for (Produto produto : lista) {
			ProdutoDTO dto = new ProdutoDTO(produto.getNome(), produto.getDescricao());
			listaDto.add(dto);
		}
		return listaDto;
	}


	
	//PUT
	public Produto editarProduto(Long id, ProdutoDTO prod) {
	Produto produto = repository.findById(id).orElseThrow(() -> new RuntimeException("Usuario não encontrado!"));
	produto.setNome(prod.nome());
	produto.setDescricao(prod.descricao());
	repository.save(produto);
		return produto;
	}
}
