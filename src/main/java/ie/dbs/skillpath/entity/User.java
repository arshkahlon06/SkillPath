
package ie.dbs.skillpath.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

// This class represents a user entity in the SkillPath application.
// JPA maps this class to the "users" table in PostgreSQL.
@Entity
@Table(name = "users")
public class User {

    // Primary key of the users table.
    // IDENTITY allows the database to generate the ID automatically.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Stores the user's full name.
    // The value cannot be NULL and has a maximum column length of 100.
    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    // Stores the user's email address.
    // Email must be provided and must be unique.
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    // Stores the hashed password, not the original plain-text password.
    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    // Defines whether the user is a STUDENT or ADMIN.
    // STRING stores the enum name as text in the database.
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UserRole role;

    // Records when the user account was created.
    // updatable = false prevents normal JPA updates to this column.
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // No-argument constructor required by JPA.
    protected User() {
    }

    // Constructor used to create a user with a name and email.
    public User(String fullName, String email) {
        this.fullName = fullName;
        this.email = email;
    }

    // JPA lifecycle callback executed before a new user is inserted.
    // Automatically sets the account creation time if it is not already set.
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    // Getters and setters allow controlled access to the private fields.

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
