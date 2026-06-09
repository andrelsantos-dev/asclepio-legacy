package br.com.asclepio.appointment;

import java.util.Optional;

public interface AppointmentService {
	
	Appointment createByBooking(Long bookingID);
	
	Appointment updateAppointment(Appointment a);
	
	Optional<Appointment> findById(Long id);

}
