package br.com.faculdade.service;

import br.com.faculdade.entity.Produto;
import br.com.faculdade.entity.ProdutoHistorico;
import br.com.faculdade.repository.ProdutoHistoricoRepository;
import br.com.faculdade.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final ProdutoHistoricoRepository historicoRepository;

    public ProdutoService(
            ProdutoRepository produtoRepository,
            ProdutoHistoricoRepository historicoRepository
    ) {
        this.produtoRepository = produtoRepository;
        this.historicoRepository = historicoRepository;
    }

    public Produto criar(Produto produto) {
        Produto salvo = produtoRepository.save(produto);
        historicoRepository.save(new ProdutoHistorico(salvo, "CRIACAO"));
        return salvo;
    }

    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public Produto atualizar(Long id, Produto dadosAtualizados) {
        Produto produto = buscarPorId(id);

        historicoRepository.save(new ProdutoHistorico(produto, "ATUALIZACAO"));

        produto.setNome(dadosAtualizados.getNome());
        produto.setPreco(dadosAtualizados.getPreco());
        produto.setQuantidadeEstoque(dadosAtualizados.getQuantidadeEstoque());

        return produtoRepository.save(produto);
    }

    public void deletar(Long id) {
        Produto produto = buscarPorId(id);

        historicoRepository.save(new ProdutoHistorico(produto, "EXCLUSAO"));

        produtoRepository.delete(produto);
    }

    public List<ProdutoHistorico> buscarHistorico(Long produtoId) {
        return historicoRepository.findByProdutoId(produtoId);
    }
}