package Backend.ResourceBookingSystem_Backend.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Backend.ResourceBookingSystem_Backend.model.Bookings;

@Repository
public interface BookingRepository
extends JpaRepository<Bookings, Long> {

}