package Backend.ResourceBookingSystem_Backend.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Backend.ResourceBookingSystem_Backend.model.Resources;

@Repository
public interface ResourceRepository
extends JpaRepository<Resources, Long> {

}