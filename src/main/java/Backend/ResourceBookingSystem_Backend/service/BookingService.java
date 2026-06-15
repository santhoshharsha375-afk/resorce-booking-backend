package Backend.ResourceBookingSystem_Backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Backend.ResourceBookingSystem_Backend.model.Bookings;
import Backend.ResourceBookingSystem_Backend.repo.BookingRepository;

@Service
public class BookingService {

    @Autowired
    BookingRepository BR;

    // SAVE BOOKING
    public Bookings saveBooking(Bookings booking) {

        return BR.save(booking);
    }

    // GET ALL BOOKINGS
    public List<Bookings> getAllBookings() {

        return BR.findAll();
    }

 // GET BOOKING BY ID
    public Bookings getBookingById(Long id) {

        return BR.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Booking Not Found"));
    }

 // DELETE BOOKING
    public String deleteBooking(Long id) {

        if (!BR.existsById(id)) {

            throw new RuntimeException("Booking Not Found");
        }

        BR.deleteById(id);

        return "Booking Deleted Successfully";
    }
}