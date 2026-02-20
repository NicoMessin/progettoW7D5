package niccolomessina.progettoW7D5.services;

import niccolomessina.progettoW7D5.entities.User;
import niccolomessina.progettoW7D5.exceptions.UnauthorizedException;
import niccolomessina.progettoW7D5.payloads.LoginDTO;
import niccolomessina.progettoW7D5.repositories.UsersRepository;
import niccolomessina.progettoW7D5.security.JWTTools;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTTools jwtTools;

    public AuthService(UsersRepository usersRepository, PasswordEncoder passwordEncoder, JWTTools jwtTools) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTools = jwtTools;
    }

    public String login(LoginDTO body) {
        User user = usersRepository.findByEmail(body.email())
                .orElseThrow(() -> new UnauthorizedException("Credenziali non valide"));

        if (!passwordEncoder.matches(body.password(), user.getPassword())) {
            throw new UnauthorizedException("Credenziali non valide");
        }

        return jwtTools.generateToken(user);
    }
}