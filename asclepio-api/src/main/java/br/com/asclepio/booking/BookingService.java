package br.com.asclepio.booking;

import java.util.List;
import java.util.Optional;

import br.com.asclepio.booking.payload.BookingPayload;


public interface BookingService {

	Booking createBooking(Booking b);
	
	List<BookingPayload> listBookingsByDoctor(Long id);
	
	 Optional<Booking> getBooking(Long id);

	void deleteBooking(Long id);

}
