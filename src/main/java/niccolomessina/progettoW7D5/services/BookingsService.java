package niccolomessina.progettoW7D5.services;

import niccolomessina.progettoW7D5.entities.Booking;
import niccolomessina.progettoW7D5.entities.Event;
import niccolomessina.progettoW7D5.entities.User;
import niccolomessina.progettoW7D5.exceptions.BadRequestException;
import niccolomessina.progettoW7D5.exceptions.NotFoundException;
import niccolomessina.progettoW7D5.payloads.BookingDTO;
import niccolomessina.progettoW7D5.repositories.BookingsRepository;
import niccolomessina.progettoW7D5.repositories.EventsRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class BookingsService {

    private final BookingsRepository bookingsRepository;
    private final EventsRepository eventsRepository;

    public BookingsService(BookingsRepository bookingsRepository, EventsRepository eventsRepository) {
        this.bookingsRepository = bookingsRepository;
        this.eventsRepository = eventsRepository;
    }

    public Booking createBooking(UUID eventId, BookingDTO body, User user) {

        Event event = eventsRepository.findById(eventId)
                .orElseThrow(() -> new NotFoundException("Evento non trovato"));

        int requestedSeats = body.seats();
        if (requestedSeats <= 0) {
            throw new BadRequestException("Numero posti non valido");
        }

        if (event.getAvailableSeats() < requestedSeats) {
            throw new BadRequestException("Posti non disponibili");
        }

        // scala i posti disponibili
        event.setAvailableSeats(event.getAvailableSeats() - requestedSeats);
        eventsRepository.save(event);

        Booking newBooking = new Booking(user, event, requestedSeats);
        newBooking.setBookingDate(LocalDate.now());

        return bookingsRepository.save(newBooking);
    }
}