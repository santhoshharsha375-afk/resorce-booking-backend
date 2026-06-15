package Backend.ResourceBookingSystem_Backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Backend.ResourceBookingSystem_Backend.model.TimeSlots;
import Backend.ResourceBookingSystem_Backend.repo.TimeSlotRepository;

@Service
public class TimeSlotService {

    @Autowired
    TimeSlotRepository TSR;

    // ADD SLOT
    public TimeSlots saveTimeSlot(TimeSlots slot) {

        return TSR.save(slot);
    }

    // GET ALL SLOTS
    public List<TimeSlots> getAllTimeSlots() {

        return TSR.findAll();
    }

    // GET SLOT BY ID
    public TimeSlots getTimeSlotById(Long id) {

        return TSR.findById(id).orElse(null);
    }

    // DELETE SLOT
    public String deleteTimeSlot(Long id) {

        TSR.deleteById(id);

        return "Time Slot Deleted Successfully";
    }
}