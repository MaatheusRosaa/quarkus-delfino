package servicos;

import entidades.ItemVenda;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import repositorios.ItemVendaRepository;

import java.util.List;

@ApplicationScoped
public class ItemVendaService {

    @Inject
    ItemVendaRepository itemVendaRepository;

    public List<ItemVenda> listarTudo() {
        return itemVendaRepository.listAll();
    }
}







