package br.com.asclepio.patient;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.asclepio.patient.payload.PatientPayload;

@Service
public class PatientServiceImpl implements PatientService{
	
	@Autowired
	PatientDao patientDao;

	@Override
	public Patient create(Patient patient) {
		return patientDao.save(patient);
	}

	@Override
	public Patient update(Patient patient) {
		return patientDao.save(patient);
	}

	@Override
	public Optional<Patient> get(Long id) {
		return patientDao.findById(id);
	}

	@Override
	public void delete(Long id) {
		patientDao.deleteById(id);
		
	}

	@Override
	public List<Patient> getAll() {
		return patientDao.findAll();
	}

	@Override
	public List<PatientPayload> getPatientsToDto() {
		return patientDao.findAllPatientRequest();
	}
	
	public List<PatientPayload> findAllPatientByDoctorRequest(Long doctorID){
		return patientDao.findAllPatientByDoctorRequest(doctorID);
	}

}
