
package com.ooline.stockpredictor.user.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ooline.stockpredictor.user.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
}