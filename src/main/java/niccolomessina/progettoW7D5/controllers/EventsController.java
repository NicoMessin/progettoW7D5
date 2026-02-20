package niccolomessina.progettoW7D5.controllers;

import niccolomessina.progettoW7D5.entities.Event;
import niccolomessina.progettoW7D5.payloads.EventDTO;
import niccolomessina.progettoW7D5.services.EventsService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/events")
public class EventsController {

    private final EventsService eventsService;

    public EventsController(EventsService eventsService) {
        this.eventsService = eventsService;
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ORGANIZER')")
    public Event postEvent(@RequestBody @Validated EventDTO body) {
        return this.eventsService.saveEvent(body);
    }
}