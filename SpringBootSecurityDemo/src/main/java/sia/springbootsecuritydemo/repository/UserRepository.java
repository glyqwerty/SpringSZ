package sia.springbootsecuritydemo.repository;

import org.springframework.data.repository.CrudRepository;
import sia.springbootsecuritydemo.domain.User;

public interface UserRepository extends CrudRepository<User,Long> {
    User findByUsername(String username);
}

