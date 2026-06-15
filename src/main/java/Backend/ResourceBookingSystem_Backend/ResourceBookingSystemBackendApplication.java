package Backend.ResourceBookingSystem_Backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ResourceBookingSystemBackendApplication {

	public static void main(String[] args) {

		SpringApplication.run(
				ResourceBookingSystemBackendApplication.class,
				args
		);

		
		
		// PRINT MESSAGE IN CONSOLE
		System.out.println(
				"**********Resource Booking System Started********"
		);
	}
}