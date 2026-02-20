package niccolomessina.progettoW7D5.entities;
import jakarta.persistence.*;
import lombok.*;
import org.jspecify.annotations.Nullable;

import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class User {

    @Id
    @GeneratedValue
    @Setter(AccessLevel.NONE)
    private UUID id;

    private String username;

    @Column(unique = true, nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.USER;

    // password salvata in modo sicuro (hash)
    @Column(nullable = false)
    @ToString.Exclude
    private String passwordHash;

    public User(String username, String email, Role role) {
        this.username = username;
        this.email = email;
        this.role = role;
    }
    public @Nullable String getPassword() {
        return "";
    }

    public void setPassword(@Nullable String encodedPassword) {
        if (encodedPassword != null) this.passwordHash = encodedPassword;
    }
}
