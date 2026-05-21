package lista.produtos.cliente.repositories;

import lista.produtos.cliente.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByLogin(String role);
}
