package servicos;

import entidades.Funcionario;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import repositorios.FuncionarioRepository;

import java.util.List;

@ApplicationScoped
public class FuncionarioService {

    @Inject
    FuncionarioRepository funcionarioRepository;

    public List<Funcionario> listarTudo() {
        return funcionarioRepository.listAll();
    }
}







