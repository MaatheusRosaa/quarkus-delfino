package recursos;

import entidades.Venda;
import jakarta.inject.Inject;
import servicos.VendaService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/vendas")
public class VendaResource {

    @Inject
    VendaService vendaService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Venda> listar() {
        return vendaService.listarTudo();
    }
}


