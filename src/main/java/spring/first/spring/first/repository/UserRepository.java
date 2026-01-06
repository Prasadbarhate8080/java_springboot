package spring.first.spring.first.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.first.spring.first.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    // 🔥 THIS LINE WAS MISSING
    User findByEmail(String email);
}
