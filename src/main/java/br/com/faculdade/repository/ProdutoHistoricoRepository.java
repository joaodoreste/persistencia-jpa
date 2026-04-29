package br.com.faculdade.repository;

import br.com.faculdade.entity.ProdutoHistorico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutoHistoricoRepository extends JpaRepository<ProdutoHistorico, Long> {

    List<ProdutoHistorico> findByProdutoId(Long produtoId);
}