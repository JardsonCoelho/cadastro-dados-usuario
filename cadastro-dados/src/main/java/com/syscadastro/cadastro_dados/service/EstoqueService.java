package com.syscadastro.cadastro_dados.service;

import com.syscadastro.cadastro_dados.entity.Estoque;
import com.syscadastro.cadastro_dados.entity.Produto;
import com.syscadastro.cadastro_dados.repository.EstoqueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EstoqueService {

    @Autowired
    private EstoqueRepository estoqueRepository;

    public Estoque salvar(Estoque estoque) {
        estoque.setDataUltimaAtualizacao(LocalDateTime.now());
        return estoqueRepository.save(estoque);
    }

    public List<Estoque> buscarPorProduto(Produto produto) {
        return estoqueRepository.findByProduto(produto);
    }

    public boolean verificarDisponibilidade(Produto produto, String variante, Integer quantidade) {
        List<Estoque> estoques = estoqueRepository.findByProdutoAndVariante(produto, variante);
        return estoques.stream()
                .filter(e -> e.getStatus() == Estoque.Status.DISPONIVEL)
                .mapToInt(Estoque::getQuantidadeDisponivel)
                .sum() >= quantidade;
    }

    public void reduzirEstoque(Produto produto, String variante, Integer quantidade) {
        List<Estoque> estoques = estoqueRepository.findByProdutoAndVariante(produto, variante);
        int restante = quantidade;
        for (Estoque estoque : estoques) {
            if (estoque.getStatus() == Estoque.Status.DISPONIVEL && restante > 0) {
                int reduzir = Math.min(restante, estoque.getQuantidadeDisponivel());
                estoque.setQuantidadeDisponivel(estoque.getQuantidadeDisponivel() - reduzir);
                restante -= reduzir;
                salvar(estoque);
            }
        }
    }

    public void adicionarEstoque(Produto produto, String variante, Integer quantidade) {
        List<Estoque> estoques = estoqueRepository.findByProdutoAndVariante(produto, variante);
        if (!estoques.isEmpty()) {
            Estoque estoque = estoques.get(0);
            estoque.setQuantidadeDisponivel(estoque.getQuantidadeDisponivel() + quantidade);
            salvar(estoque);
        } else {
            Estoque novoEstoque = new Estoque();
            novoEstoque.setProduto(produto);
            novoEstoque.setVariante(variante);
            novoEstoque.setQuantidadeDisponivel(quantidade);
            salvar(novoEstoque);
        }
    }
}