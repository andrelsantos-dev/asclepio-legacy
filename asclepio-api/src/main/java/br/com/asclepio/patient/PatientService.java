package br.com.asclepio.patient;

import java.util.List;
import java.util.Optional;

import br.com.asclepio.patient.payload.PatientPayload;

public interface PatientService {
	Patient create(Patient patient);
	Patient update(Patient patient);
	Optional<Patient> get(Long id);
	void delete(Long id);
	List<Patient> getAll();
	
	List<PatientPayload> getPatientsToDto();
	
	List<PatientPayload> findAllPatientByDoctorRequest(Long doctorID);
}
