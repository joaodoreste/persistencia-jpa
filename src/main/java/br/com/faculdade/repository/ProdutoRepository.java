package br.com.faculdade.repository;

import br.com.faculdade.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findByNomeContainingIgnoreCase(String nome);

    List<Produto> findByQuantidadeEstoqueLessThan(Integer quantidade);
}