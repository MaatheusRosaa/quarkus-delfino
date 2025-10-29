package servicos;

import entidades.Fabricante;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import repositorios.FabricanteRepository;

import java.util.List;

@ApplicationScoped
public class FabricanteService {

    @Inject
    FabricanteRepository fabricanteRepository;

    public List<Fabricante> listarTudo() {
        return fabricanteRepository.listAll();
    }
}







