package Backend.ResourceBookingSystem_Backend.model;

import java.io.Serializable;

public class RolemappingPK implements Serializable {

    private Long role;

    private Long resourceId;

    public RolemappingPK() {
    }

    public RolemappingPK(Long role, Long resourceId) {
        this.role = role;
        this.resourceId = resourceId;
    }
}