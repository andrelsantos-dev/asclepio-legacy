package br.com.asclepio.booking;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.asclepio.auth.payload.ApiResponse;
import br.com.asclepio.booking.payload.BookingPayload;
import br.com.asclepio.booking.payload.ModelParserBooking;

@RestController
@RequestMapping("/api/booking")
public class BookingController {
	
	@Autowired
	BookingService bookingService;
	
	@PostMapping
	public ApiResponse createBooking(@RequestBody BookingPayload bookingDTO){
		Booking b =  ModelParserBooking.dtoToBooking(bookingDTO);
		b = bookingService.createBooking(b);
		
		return ApiResponse.sucessCreate(b);
	}
	
	@GetMapping(path = {"/doctor/{id}"})
	public ApiResponse ListBookings(@PathVariable Long id){
		List<BookingPayload> bookings = bookingService.listBookingsByDoctor(id);
		
		return ApiResponse.sucessCreate(bookings);
	}
	
	@GetMapping(path = {"/{id}"})
	public ApiResponse getBooking(@PathVariable Long id){
		Optional<Booking> o = bookingService.getBooking(id);
		ApiResponse r;
		
		if(o.isPresent()) {
			BookingPayload p = ModelParserBooking.bookingToDto(o.get());
			r = ApiResponse.sucessGet(p);
		}else {
			r = ApiResponse.erro("Objeto nao Encontrado");
		}
		
		return r;
	}
	
	@DeleteMapping(path = {"/{id}"})
	public ApiResponse deleteBooking(@PathVariable Long id){
		bookingService.deleteBooking(id);
		
		return ApiResponse.sucessDelete();
	}

}
