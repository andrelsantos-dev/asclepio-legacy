package br.com.asclepio.appointment;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.asclepio.booking.Booking;
import br.com.asclepio.booking.BookingService;
import br.com.asclepio.exception.AppException;

@Service
public class AppointmentServiceImpl implements AppointmentService{

	@Autowired
	AppointmentDao dao;
	
	@Autowired
	BookingService bookingService;
	
	public Appointment createByBooking(Long bookingID) {
		Appointment a = null;
		Booking booking = bookingService.getBooking(bookingID)
                .orElseThrow(() -> new AppException("Reserva não encontrada"));
		
		List<Appointment> aps =  dao.findByBooking(booking);
		if(aps.isEmpty()) {
			a = new Appointment();
			a.setBooking(booking);			
			a = dao.save(a);
		}else {
			a = aps.get(0);
		}
		
		return a;
	}
	
	public Optional<Appointment> findById(Long id){
		return dao.findById(id);
	}
	
	public Appointment updateAppointment(Appointment a) {
		return dao.save(a);
	}
	
}
