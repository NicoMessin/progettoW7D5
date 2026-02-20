package niccolomessina.progettoW7D5.repositories;

import niccolomessina.progettoW7D5.entities.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventsRepository extends JpaRepository<Event, UUID> { }