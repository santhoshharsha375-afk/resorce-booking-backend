package Backend.ResourceBookingSystem_Backend.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Backend.ResourceBookingSystem_Backend.model.TimeSlots;

@Repository
public interface TimeSlotRepository
extends JpaRepository<TimeSlots, Long> {

}