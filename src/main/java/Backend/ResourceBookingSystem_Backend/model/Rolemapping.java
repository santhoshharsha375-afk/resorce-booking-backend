package Backend.ResourceBookingSystem_Backend.model;

import jakarta.persistence.*;

@Entity
@IdClass(RolemappingPK.class)
public class Rolemapping {

    @Id
    Long role;

    @Id
    Long resourceId;

    public Long getRole() {
        return role;
    }

    public void setRole(Long role) {
        this.role = role;
    }

    public Long getResourceId() {
        return resourceId;
    }

    public void setResourceId(Long resourceId) {
        this.resourceId = resourceId;
    }
}