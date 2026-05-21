package lista.produtos.cliente.services;

import lista.produtos.cliente.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository repository;

    public UserDetails loadByUsername(String username) throws UsernameNotFoundException {
        return repository.findByLogin(username);
    }
}
