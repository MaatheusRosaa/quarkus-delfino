package recursos;

import entidades.Funcionario;
import jakarta.inject.Inject;
import servicos.FuncionarioService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/funcionarios")
public class FuncionarioResource {

    @Inject
    FuncionarioService funcionarioService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Funcionario> listar() {
        return funcionarioService.listarTudo();
    }
}


