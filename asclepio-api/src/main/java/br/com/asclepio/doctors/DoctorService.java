package br.com.asclepio.doctors;

import java.util.List;
import java.util.Optional;

import br.com.asclepio.doctors.payload.DoctorRequest;

public interface DoctorService {
	
	Doctor createDoctor(Doctor doctor);
	Doctor updateDoctor(Doctor doctor);
	Optional<Doctor> getDoctor(Long id);
	void deleteDoctor(Long id);
	List<Doctor> getDoctors();
	
	List<DoctorRequest> getDoctorsToDto();
	List<DoctorRequest> getDoctorsToDto(String param);
	
	void validateDoctor(Doctor doctor);
	

}
