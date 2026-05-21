package lista.produtos.cliente.services;

import lista.produtos.cliente.models.ClienteModel;
import lista.produtos.cliente.repositories.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public ClienteModel salvar(ClienteModel clienteModel) {
        return repository.save(clienteModel);
    }

    public List<ClienteModel> getAll() {
        return repository.findAll();
    }
}
