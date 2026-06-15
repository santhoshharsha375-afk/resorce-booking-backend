package Backend.ResourceBookingSystem_Backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import Backend.ResourceBookingSystem_Backend.model.TimeSlots;
import Backend.ResourceBookingSystem_Backend.service.TimeSlotService;

@RestController
@RequestMapping("/timeslots")
@CrossOrigin("*")
public class TimeSlotController {

    @Autowired
    TimeSlotService service;

    @GetMapping
    public List<TimeSlots> getAllTimeSlots() {
        return service.getAllTimeSlots();
    }

    @PostMapping
    public TimeSlots saveTimeSlot(@RequestBody TimeSlots slot) {
        return service.saveTimeSlot(slot);
    }
}