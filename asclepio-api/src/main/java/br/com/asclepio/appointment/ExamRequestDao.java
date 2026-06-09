package br.com.asclepio.appointment;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ExamRequestDao extends JpaRepository<ExamRequest, Long>{
	
	List<ExamRequest> findByAppointment(Appointment appointment);
	
	@Query("SELECT p FROM ExamRequest p "
			+ "INNER JOIN p.appointment a "
			+ "INNER JOIN a.booking b WHERE "
			+ " b.doctor.id = :doctorID and "
			+ " b.patient.id = :patientID" )
	List<ExamRequest> findByDoctorAndPatient(@Param("doctorID") Long doctorID,
    		@Param("patientID") Long patientID);
	
}
