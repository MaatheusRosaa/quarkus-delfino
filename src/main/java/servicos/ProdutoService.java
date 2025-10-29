package servicos;

import entidades.Produto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import repositorios.ProdutoRepository;

import java.util.List;

@ApplicationScoped
public class ProdutoService {

    @Inject
    ProdutoRepository produtoRepository;

    public List<Produto> listarTudo() {
        return produtoRepository.listAll();
    }
}







