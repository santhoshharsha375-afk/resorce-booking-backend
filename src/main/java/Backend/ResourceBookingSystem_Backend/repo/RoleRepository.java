package Backend.ResourceBookingSystem_Backend.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Backend.ResourceBookingSystem_Backend.model.Roles;

@Repository
public interface RoleRepository
extends JpaRepository<Roles, Long> {

}