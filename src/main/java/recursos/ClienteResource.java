package recursos;

import entidades.Cliente;
import jakarta.inject.Inject;
import servicos.ClienteService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/clientes")
public class ClienteResource {

    @Inject
    ClienteService clienteService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Cliente> listar() {
        return clienteService.listarTudo();
    }
}


