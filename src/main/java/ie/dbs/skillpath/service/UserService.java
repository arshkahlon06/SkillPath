
package ie.dbs.skillpath.service;

import ie.dbs.skillpath.entity.User;
import ie.dbs.skillpath.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Spring provides the required objects through the constructor.
    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Find a user using their email address.
    @Transactional(readOnly = true)
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Check whether an email is already registered.
    @Transactional(readOnly = true)
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    // Register a new student account.
    @Transactional
    public User registerUser(User user, String rawPassword) {

        if (emailExists(user.getEmail())) {
            throw new IllegalArgumentException(
                    "An account with this email already exists."
            );
        }

        user.setPasswordHash(passwordEncoder.encode(rawPassword));

        // Public registration must never create an admin account.
        user.setRole(ie.dbs.skillpath.entity.UserRole.STUDENT);

        return userRepository.save(user);
    }

    // Retrieve all registered users.
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
