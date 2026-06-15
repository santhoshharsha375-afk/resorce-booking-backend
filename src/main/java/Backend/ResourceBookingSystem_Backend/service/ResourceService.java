package Backend.ResourceBookingSystem_Backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Backend.ResourceBookingSystem_Backend.model.Resources;
import Backend.ResourceBookingSystem_Backend.repo.ResourceRepository;

@Service
public class ResourceService {

    @Autowired
    ResourceRepository RR;

    // SAVE RESOURCE
    public Resources saveResource(Resources resource) {

        return RR.save(resource);
    }

    // GET ALL RESOURCES
    public List<Resources> getAllResources() {

        return RR.findAll();
    }

    // GET RESOURCE BY ID
    public Resources getResourceById(Long id) {

        return RR.findById(id)
                .orElse(null);
    }

    // DELETE RESOURCE
    public String deleteResource(Long id) {

        RR.deleteById(id);

        return "Resource Deleted Successfully";
    }
}