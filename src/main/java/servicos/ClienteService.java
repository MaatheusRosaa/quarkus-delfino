package servicos;

import entidades.Cliente;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import repositorios.ClienteRepository;

import java.util.List;

@ApplicationScoped
public class ClienteService {

    @Inject
    ClienteRepository clienteRepository;

    public List<Cliente> listarTudo() {
        return clienteRepository.listAll();
    }
}







