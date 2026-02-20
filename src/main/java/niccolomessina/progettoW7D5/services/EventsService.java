package niccolomessina.progettoW7D5.services;

import niccolomessina.progettoW7D5.entities.Event;
import niccolomessina.progettoW7D5.entities.Role;
import niccolomessina.progettoW7D5.entities.User;
import niccolomessina.progettoW7D5.exceptions.BadRequestException;
import niccolomessina.progettoW7D5.exceptions.NotFoundException;
import niccolomessina.progettoW7D5.payloads.EventDTO;
import niccolomessina.progettoW7D5.repositories.EventsRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class EventsService {

    private final EventsRepository eventsRepository;

    public EventsService(EventsRepository eventsRepository) {
        this.eventsRepository = eventsRepository;
    }

    public Event createEvent(EventDTO body, User creator) {

        if (creator.getRole() != Role.ORGANIZER) {
            throw new BadRequestException("Solo gli organizzatori possono creare eventi");
        }

        if (body.dateTime().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("La data dell'evento deve essere futura");
        }

        Event newEvent = new Event(
                body.title(),
                body.description(),
                body.dateTime(),
                body.location(),
                body.totalSeats(),
                creator
        );

        return eventsRepository.save(newEvent);
    }

    public Event updateEvent(UUID eventId, EventDTO body, User user) {

        Event event = eventsRepository.findById(eventId)
                .orElseThrow(() -> new NotFoundException("Evento non trovato"));

        if (!event.getCreator().getId().equals(user.getId())) {
            throw new BadRequestException("Puoi modificare solo i tuoi eventi");
        }

        event.setTitle(body.title());
        event.setDescription(body.description());
        event.setDateTime(body.dateTime());
        event.setLocation(body.location());
        event.setTotalSeats(body.totalSeats());

        // ricalcolo posti disponibili se aumentano i posti
        if (event.getAvailableSeats() > body.totalSeats()) {
            event.setAvailableSeats(body.totalSeats());
        }

        return eventsRepository.save(event);
    }

    public void deleteEvent(UUID eventId, User user) {

        Event event = eventsRepository.findById(eventId)
                .orElseThrow(() -> new NotFoundException("Evento non trovato"));

        if (!event.getCreator().getId().equals(user.getId())) {
            throw new BadRequestException("Puoi eliminare solo i tuoi eventi");
        }

        eventsRepository.delete(event);
    }
    public java.util.List<Event> getAll() {
        return eventsRepository.findAll();
    }
}