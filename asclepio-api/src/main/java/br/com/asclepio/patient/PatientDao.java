package br.com.asclepio.patient;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.asclepio.patient.payload.PatientPayload;

public interface PatientDao extends JpaRepository<Patient, Long>{
	
	@Query("SELECT new br.com.asclepio.patient.payload.PatientPayload(p.id, p.name, p.cellPhone, p.birthDate,  p.cpf) "
			+ " FROM Patient p")
    public List<PatientPayload> findAllPatientRequest();
	
	
	@Query("SELECT new br.com.asclepio.patient.payload.PatientPayload(p.id, p.name, p.cellPhone, p.birthDate,  p.cpf)  FROM Patient p where p.id in "
			+ " ( SELECT p.id "
			+ " FROM Booking b inner join b.patient p inner join b.doctor d WHERE d.id = :doctorID ) ")
    public List<PatientPayload> findAllPatientByDoctorRequest(@Param("doctorID") Long doctorID);

}
