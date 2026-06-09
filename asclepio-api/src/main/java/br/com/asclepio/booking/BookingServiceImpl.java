package br.com.asclepio.booking;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.asclepio.booking.payload.BookingPayload;
import br.com.asclepio.booking.payload.ModelParserBooking;
import br.com.asclepio.doctors.Doctor;
import br.com.asclepio.exception.InvalidEntityException;

@Service
public class BookingServiceImpl implements BookingService{
	
	@Autowired
	BookingDao bookingDao;
	
	public Booking createBooking(Booking b) {
		validateBooking(b);
		return bookingDao.save(b);
	}
	
	public void deleteBooking(Long id) {
		bookingDao.deleteById(id);
	}
	
	public Optional<Booking> getBooking(Long id) {
		return bookingDao.findById(id);
	}
	
	private Boolean verifyBookinAvailable(Booking b) {
		List<Booking> bookings = bookingDao.findBookingsConflict(b.getDoctorId(), b.getStart(), b.getEnd());
		return !bookings.isEmpty();
	}
	
	public void validateBooking(Booking booking) {
		
		if(booking.getDoctor() == null) {
			throw new InvalidEntityException("Medico", null);
		}
		
		if(booking.getStart() == null) {
			throw new InvalidEntityException("Horario Inicial", null);
		}
		
		if(booking.getEnd() == null) {
			throw new InvalidEntityException("Horario Final", null);
		}
		
		if(booking.getStart().after(booking.getEnd())) {
			throw new InvalidEntityException("Hora Termino deve ser maior que a inicial");
		}
		
		if(new Date().after(booking.getStart())) {
			throw new InvalidEntityException("Agendamento deve ser maior que o horario atual");
		}
		
		if(verifyBookinAvailable(booking)) {
			throw new InvalidEntityException("Conflito entre horarios");
		}
	}
	
	@Override
	public List<BookingPayload> listBookingsByDoctor(Long id) {
		List<Booking> bookings = bookingDao.findByDoctor(new Doctor(id));
		
		List<BookingPayload> BookingsPayload = bookings.stream()
				.collect(
					    Collectors.mapping(
					      p -> ModelParserBooking.bookingToDto(p),
					      Collectors.toList()));
		return BookingsPayload;
	}

}
