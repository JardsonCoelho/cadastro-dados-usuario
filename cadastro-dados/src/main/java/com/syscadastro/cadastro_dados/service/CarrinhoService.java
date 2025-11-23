package com.syscadastro.cadastro_dados.service;

import com.syscadastro.cadastro_dados.entity.Carrinho;
import com.syscadastro.cadastro_dados.entity.Cliente;
import com.syscadastro.cadastro_dados.entity.ItemCarrinho;
import com.syscadastro.cadastro_dados.entity.Produto;
import com.syscadastro.cadastro_dados.repository.CarrinhoRepository;
import com.syscadastro.cadastro_dados.repository.ItemCarrinhoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class CarrinhoService {

    @Autowired
    private CarrinhoRepository carrinhoRepository;

    @Autowired
    private ItemCarrinhoRepository itemCarrinhoRepository;

    public Carrinho obterOuCriarCarrinho(Cliente cliente) {
        Optional<Carrinho> carrinhoOpt = carrinhoRepository.findByCliente(cliente);
        if (carrinhoOpt.isPresent()) {
            return carrinhoOpt.get();
        } else {
            Carrinho novoCarrinho = new Carrinho();
            novoCarrinho.setCliente(cliente);
            novoCarrinho.setValorTotal(BigDecimal.ZERO);
            novoCarrinho.setTotalItens(0);
            return carrinhoRepository.save(novoCarrinho);
        }
    }

    public ItemCarrinho adicionarItem(Carrinho carrinho, Produto produto, Integer quantidade) {
        Optional<ItemCarrinho> itemExistente = itemCarrinhoRepository.findByCarrinhoAndProduto(carrinho, produto);
        ItemCarrinho item;
        if (itemExistente.isPresent()) {
            item = itemExistente.get();
            item.setQuantidade(item.getQuantidade() + quantidade);
        } else {
            item = new ItemCarrinho();
            item.setCarrinho(carrinho);
            item.setProduto(produto);
            item.setQuantidade(quantidade);
            item.setPrecoUnitario(produto.getPreco());
        }
        item.setSubtotal(item.getPrecoUnitario().multiply(BigDecimal.valueOf(item.getQuantidade())));
        itemCarrinhoRepository.save(item);
        atualizarCarrinho(carrinho);
        return item;
    }

    public void removerItem(Long itemId) {
        Optional<ItemCarrinho> itemOpt = itemCarrinhoRepository.findById(itemId);
        if (itemOpt.isPresent()) {
            Carrinho carrinho = itemOpt.get().getCarrinho();
            itemCarrinhoRepository.deleteById(itemId);
            atualizarCarrinho(carrinho);
        }
    }

    public void atualizarQuantidadeItem(Long itemId, Integer quantidade) {
        Optional<ItemCarrinho> itemOpt = itemCarrinhoRepository.findById(itemId);
        if (itemOpt.isPresent()) {
            ItemCarrinho item = itemOpt.get();
            item.setQuantidade(quantidade);
            item.setSubtotal(item.getPrecoUnitario().multiply(BigDecimal.valueOf(quantidade)));
            itemCarrinhoRepository.save(item);
            atualizarCarrinho(item.getCarrinho());
        }
    }

    private void atualizarCarrinho(Carrinho carrinho) {
        BigDecimal total = carrinho.getItens().stream()
                .map(ItemCarrinho::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        Integer totalItens = carrinho.getItens().stream()
                .mapToInt(ItemCarrinho::getQuantidade)
                .sum();
        carrinho.setValorTotal(total);
        carrinho.setTotalItens(totalItens);
        carrinho.setDataAtualizacao(LocalDateTime.now());
        carrinhoRepository.save(carrinho);
    }

    public void limparCarrinho(Carrinho carrinho) {
        itemCarrinhoRepository.deleteAll(carrinho.getItens());
        carrinho.getItens().clear();
        carrinho.setValorTotal(BigDecimal.ZERO);
        carrinho.setTotalItens(0);
        carrinhoRepository.save(carrinho);
    }
}