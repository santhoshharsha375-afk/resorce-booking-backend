package Backend.ResourceBookingSystem_Backend.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Backend.ResourceBookingSystem_Backend.model.Rolemapping;
import Backend.ResourceBookingSystem_Backend.model.RolemappingPK;

@Repository
public interface RolemappingRepository
extends JpaRepository<Rolemapping, RolemappingPK> {

}