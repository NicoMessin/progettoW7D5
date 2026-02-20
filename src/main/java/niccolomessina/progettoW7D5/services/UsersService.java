package niccolomessina.progettoW7D5.services;

import niccolomessina.progettoW7D5.entities.Role;
import niccolomessina.progettoW7D5.entities.User;
import niccolomessina.progettoW7D5.exceptions.BadRequestException;
import niccolomessina.progettoW7D5.exceptions.NotFoundException;
import niccolomessina.progettoW7D5.payloads.UserDTO;
import niccolomessina.progettoW7D5.repositories.UsersRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class UsersService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    public UsersService(UsersRepository usersRepository, PasswordEncoder passwordEncoder) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User saveUser(UserDTO body) {
        if (body.dataNascita().isAfter(LocalDate.now()))
            throw new BadRequestException("La data di nascita deve essere precedente alla data di oggi");

        if (this.usersRepository.existsByEmail(body.email()))
            throw new BadRequestException("Esiste già un account con questa email");

        Role role;
        if (body.role().equalsIgnoreCase("user") || body.role().equalsIgnoreCase("utente")) {
            role = Role.USER;
        } else if (body.role().equalsIgnoreCase("organizer") || body.role().equalsIgnoreCase("organizzatore")) {
            role = Role.ORGANIZER;
        } else {
            throw new BadRequestException("Il ruolo può essere organizer o user");
        }

        User newUser = new User(
                body.nome(),
                body.cognome(),
                body.dataNascita(),
                body.email(),
                passwordEncoder.encode(body.password()),
                role
        );

        this.usersRepository.save(newUser);
        System.out.println("User salvato");
        return newUser;
    }
    public User findById(UUID id) {
        return usersRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User non trovato"));
    }
}
