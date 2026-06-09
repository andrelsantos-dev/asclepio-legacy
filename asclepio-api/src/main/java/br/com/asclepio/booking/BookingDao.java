package br.com.asclepio.booking;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.asclepio.doctors.Doctor;

public interface BookingDao extends JpaRepository<Booking, Long> {
	
	List<Booking> findByDoctor(Doctor doctor);
	
	List<Booking> findByStartAndEndAndDoctor(Date start, Date end, Doctor doctor);
	
	@Query("SELECT b FROM Booking b INNER JOIN b.doctor d WHERE "
			+ " d.id = :id and not "
			+ "( :endDate < b.start or b.end < :startDate )")
    public List<Booking> findBookingsConflict(
    		@Param("id") Long id,
    		@Param("startDate") Date startDate,
    		@Param("endDate") Date endDate );

}
