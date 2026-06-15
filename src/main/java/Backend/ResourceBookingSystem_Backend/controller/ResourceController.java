package Backend.ResourceBookingSystem_Backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import Backend.ResourceBookingSystem_Backend.model.Resources;
import Backend.ResourceBookingSystem_Backend.service.ResourceService;

@RestController
@RequestMapping("/resources")
@CrossOrigin("*")
public class ResourceController {

    @Autowired
    ResourceService service;

    @GetMapping
    public List<Resources> getAllResources() {
        return service.getAllResources();
    }

    @PostMapping
    public Resources saveResource(@RequestBody Resources resource) {
        return service.saveResource(resource);
    }
}