package niccolomessina.progettoW7D5.repositories;

import niccolomessina.progettoW7D5.entities.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BookingsRepository extends JpaRepository<Booking, UUID> { }