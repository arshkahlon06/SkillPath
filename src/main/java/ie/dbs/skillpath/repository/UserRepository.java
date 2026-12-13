package ie.dbs.skillpath.repository;

import ie.dbs.skillpath.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Repository layer: handles database operations for User entities.
// Spring Data JPA automatically provides the implementation.
public interface UserRepository extends JpaRepository<User, Long> {

    // Finds a user by their email address.
    // Optional means a user may be found, or no user may exist.
    Optional<User> findByEmail(String email);

    // Checks whether a user with this email already exists.
    // Returns true or false.
    boolean existsByEmail(String email);
}