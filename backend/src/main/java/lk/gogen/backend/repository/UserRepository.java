package lk.gogen.backend.repository;

import java.util.Optional;
import lk.gogen.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> findByEmail(String email);
}
