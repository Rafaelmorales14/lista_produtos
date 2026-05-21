package lista.produtos.cliente.controllers;

import lista.produtos.cliente.models.ClienteModel;
import lista.produtos.cliente.repositories.ClienteRepository;
import lista.produtos.cliente.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/clientes")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @GetMapping
    public List<ClienteModel> getAll() {
        return service.getAll();
    }

    @PostMapping
    public ClienteModel salvar(@RequestBody ClienteModel cliente) {
        return service.salvar(cliente);
    }


}
