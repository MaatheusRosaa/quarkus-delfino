package entidades;


import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String cpf;

    @OneToMany(mappedBy = "funcionario")
    private List<Venda> vendas;
}