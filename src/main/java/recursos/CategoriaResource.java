package recursos;

import entidades.Categoria;
import jakarta.inject.Inject;
import servicos.CategoriaService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/categorias")
public class CategoriaResource {

    @Inject
    CategoriaService categoriaService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Categoria> listar() {
        return categoriaService.listarTudo();
    }
}


