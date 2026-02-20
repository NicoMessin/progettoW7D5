package niccolomessina.progettoW7D5.controllers;

import niccolomessina.progettoW7D5.entities.Booking;
import niccolomessina.progettoW7D5.entities.User;
import niccolomessina.progettoW7D5.payloads.BookingDTO;
import niccolomessina.progettoW7D5.services.BookingsService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/bookings")
public class BookingsController {

    private final BookingsService bookingsService;

    public BookingsController(BookingsService bookingsService) {
        this.bookingsService = bookingsService;
    }

    @PostMapping("/{eventId}")
    public Booking postBooking(@PathVariable UUID eventId,
                               @RequestBody @Validated BookingDTO body,
                               @AuthenticationPrincipal User currentUser) {
        return bookingsService.createBooking(eventId, body, currentUser);
    }
}