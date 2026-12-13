
package ie.dbs.skillpath.service;

import ie.dbs.skillpath.entity.User;
import ie.dbs.skillpath.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

// Marks this class as a Spring service component.
// It contains the business logic related to user accounts.
@Service
public class UserService {

    // Repository handles database operations for User entities.
    private final UserRepository userRepository;

    // PasswordEncoder is used to securely hash passwords.
    private final PasswordEncoder passwordEncoder;

    // Constructor injection: Spring provides both dependencies.
    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Finds a user using their email address.
    // Optional means the user may or may not exist.
    // readOnly = true indicates this operation is intended for reading.
    @Transactional(readOnly = true)
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Checks whether an email address is already registered.
    @Transactional(readOnly = true)
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    // Registers a new student account.
    // @Transactional manages the database operation as a transaction.
    @Transactional
    public User registerUser(User user, String rawPassword) {

        // Prevents registration using an email that already exists.
        if (emailExists(user.getEmail())) {
            throw new IllegalArgumentException(
                    "An account with this email already exists."
            );
        }

        // Hashes the original password using the configured PasswordEncoder.
        // Only the encoded password is stored, never the plain-text password.
        user.setPasswordHash(passwordEncoder.encode(rawPassword));

        // Public registration always assigns the STUDENT role.
        // Users cannot choose ADMIN through the registration form.
        user.setRole(ie.dbs.skillpath.entity.UserRole.STUDENT);

        // Saves the new user through the repository.
        // Returns the saved User entity.
        return userRepository.save(user);
    }

    // Retrieves all registered users.
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
