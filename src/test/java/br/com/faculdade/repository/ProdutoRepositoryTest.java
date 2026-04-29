package br.com.faculdade.repository;

import br.com.faculdade.entity.Produto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ProdutoRepositoryTest {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Test
    void deveSalvarProduto() {
        Produto produto = new Produto();
        produto.setNome("Notebook");
        produto.setPreco(new BigDecimal("3500.00"));
        produto.setQuantidadeEstoque(10);

        Produto salvo = produtoRepository.save(produto);

        assertThat(salvo.getId()).isNotNull();
        assertThat(salvo.getNome()).isEqualTo("Notebook");
    }

    @Test
    void deveBuscarProdutoPorNome() {
        Produto produto = new Produto();
        produto.setNome("Mouse Gamer");
        produto.setPreco(new BigDecimal("150.00"));
        produto.setQuantidadeEstoque(5);

        produtoRepository.save(produto);

        var resultado = produtoRepository.findByNomeContainingIgnoreCase("mouse");

        assertThat(resultado).isNotEmpty();
    }
}