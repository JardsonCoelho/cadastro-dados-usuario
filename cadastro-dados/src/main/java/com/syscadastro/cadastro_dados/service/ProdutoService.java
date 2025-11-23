package com.syscadastro.cadastro_dados.service;

import com.syscadastro.cadastro_dados.entity.Produto;
import com.syscadastro.cadastro_dados.entity.Categoria;
import com.syscadastro.cadastro_dados.entity.Marca;
import com.syscadastro.cadastro_dados.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Optional<Produto> buscarPorId(Long id) {
        return produtoRepository.findById(id);
    }

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public List<Produto> buscarPorCategoria(Categoria categoria) {
        return produtoRepository.findByCategoria(categoria);
    }

    public List<Produto> buscarPorMarca(Marca marca) {
        return produtoRepository.findByMarca(marca);
    }

    public List<Produto> buscarPorTitulo(String titulo) {
        return produtoRepository.findByTituloContainingIgnoreCase(titulo);
    }

    public List<Produto> buscarPorPalavraChave(String keyword) {
        return produtoRepository.searchByKeyword(keyword);
    }

    public void deletar(Long id) {
        produtoRepository.deleteById(id);
    }
}