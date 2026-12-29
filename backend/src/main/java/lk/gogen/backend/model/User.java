package lk.gogen.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String userId;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    protected User() {
    }

    protected User(String fullName, String email, String passwordHash) {
        this.fullName = fullName;
        this.email = email.trim().toLowerCase(java.util.Locale.ROOT);
        this.passwordHash = passwordHash;
    }

    public abstract String getRole();

    public String getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public String getPasswordHash() { return passwordHash; }
}
