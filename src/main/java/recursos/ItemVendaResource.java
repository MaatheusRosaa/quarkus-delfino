package recursos;

import entidades.ItemVenda;
import jakarta.inject.Inject;
import servicos.ItemVendaService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/itens-venda")
public class ItemVendaResource {

    @Inject
    ItemVendaService itemVendaService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<ItemVenda> listar() {
        return itemVendaService.listarTudo();
    }
}


