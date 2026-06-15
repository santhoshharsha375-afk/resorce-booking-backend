package Backend.ResourceBookingSystem_Backend.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Backend.ResourceBookingSystem_Backend.model.Users;

@Repository
public interface UserRepository
extends JpaRepository<Users, Long> {

    boolean existsByEmail(String email);

    Users findByEmail(String email);
}