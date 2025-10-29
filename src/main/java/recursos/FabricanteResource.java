package recursos;

import entidades.Fabricante;
import jakarta.inject.Inject;
import servicos.FabricanteService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/fabricantes")
public class FabricanteResource {

    @Inject
    FabricanteService fabricanteService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Fabricante> listar() {
        return fabricanteService.listarTudo();
    }
}


