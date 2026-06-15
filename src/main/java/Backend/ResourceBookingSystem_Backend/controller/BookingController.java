package Backend.ResourceBookingSystem_Backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import Backend.ResourceBookingSystem_Backend.model.Bookings;
import Backend.ResourceBookingSystem_Backend.service.BookingService;

@RestController
@RequestMapping("/bookings")
@CrossOrigin("*")
public class BookingController {

    @Autowired
    BookingService service;

    // GET ALL BOOKINGS
    @GetMapping
    public List<Bookings> getAllBookings() {
        return service.getAllBookings();
    }

    // SAVE BOOKING
    @PostMapping
    public Bookings saveBooking(@RequestBody Bookings booking) {
        return service.saveBooking(booking);
    }

    // GET BOOKING BY ID
    @GetMapping("/{id}")
    public Bookings getBookingById(@PathVariable Long id) {
        return service.getBookingById(id);
    }

    // DELETE BOOKING
    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable Long id) {
        return service.deleteBooking(id);
    }
   
}