package niccolomessina.progettoW7D5.services;

import niccolomessina.progettoW7D5.entities.Event;
import niccolomessina.progettoW7D5.entities.User;
import niccolomessina.progettoW7D5.exceptions.BadRequestException;
import niccolomessina.progettoW7D5.payloads.EventDTO;
import niccolomessina.progettoW7D5.repositories.EventsRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class EventsService {

    private final EventsRepository eventsRepository;
    private final UsersService usersService;

    public EventsService(EventsRepository eventsRepository, UsersService usersService) {
        this.eventsRepository = eventsRepository;
        this.usersService = usersService;
    }

    public Event saveEvent(EventDTO body) {
        User organizer = this.usersService.findById(body.organizerId());

        if (body.date().isBefore(LocalDate.now()))
            throw new BadRequestException("La data dell'evento deve essere successiva alla data di oggi");

        Event newEvent = new Event(
                body.title(),
                body.description(),
                body.date(),
                body.location(),
                body.maxSeats(),
                organizer
        );

        this.eventsRepository.save(newEvent);
        System.out.println("Evento salvato");
        return newEvent;
    }
}