package br.com.asclepio.appointment;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.asclepio.booking.Booking;

public interface AppointmentDao extends JpaRepository<Appointment, Long>{
	
	List<Appointment> findByBooking(Booking booking);
	
}
