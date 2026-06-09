package br.com.asclepio.appointment;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AnamneseDao extends JpaRepository<Anamnese, Long> {
	
	@Query("SELECT a FROM Anamnese a WHERE "
			+ " a.doctor.id = :doctorID and "
			+ " a.patient.id = :patientID")
    public List<Anamnese> findAnamneses(
    		@Param("doctorID") Long doctorID,
    		@Param("patientID") Long patientID );

}
