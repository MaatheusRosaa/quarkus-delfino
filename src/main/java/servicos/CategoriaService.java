package servicos;

import entidades.Categoria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import repositorios.CategoriaRepository;

import java.util.List;

@ApplicationScoped
public class CategoriaService {

    @Inject
    CategoriaRepository categoriaRepository;

    public List<Categoria> listarTudo() {
        return categoriaRepository.listAll();
    }
}







