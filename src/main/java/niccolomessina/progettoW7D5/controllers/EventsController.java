package niccolomessina.progettoW7D5.controllers;

import niccolomessina.progettoW7D5.entities.Event;
import niccolomessina.progettoW7D5.entities.User;
import niccolomessina.progettoW7D5.payloads.EventDTO;
import niccolomessina.progettoW7D5.services.EventsService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/events")
public class EventsController {

    private final EventsService eventsService;

    public EventsController(EventsService eventsService) {
        this.eventsService = eventsService;
    }

    @GetMapping
    public Iterable<Event> getAll() {
        return eventsService.getAll(); // se vuoi lista pubblica
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ORGANIZER')")
    public Event create(@RequestBody @Validated EventDTO body,
                        @AuthenticationPrincipal User user) {
        return eventsService.createEvent(body, user);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ORGANIZER')")
    public Event update(@PathVariable UUID id,
                        @RequestBody @Validated EventDTO body,
                        @AuthenticationPrincipal User user) {
        return eventsService.updateEvent(id, body, user);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ORGANIZER')")
    public void delete(@PathVariable UUID id,
                       @AuthenticationPrincipal User user) {
        eventsService.deleteEvent(id, user);
    }
}