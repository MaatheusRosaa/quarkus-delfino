package servicos;

import entidades.Venda;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import repositorios.VendaRepository;

import java.util.List;

@ApplicationScoped
public class VendaService {

    @Inject
    VendaRepository vendaRepository;

    public List<Venda> listarTudo() {
        return vendaRepository.listAll();
    }
}







