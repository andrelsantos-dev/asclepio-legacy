package br.com.asclepio.appointment;

import java.util.List;

public interface PrescriptionService {

	Prescription findPrescriptionByAppointment(Long appointmentID);
	
	List<Prescription> findByDoctorAndPatient(Long doctorID,Long patientID);
	
	Prescription updatePrescription(Prescription prescription);
	
	Prescription createPrescription(Prescription prescription);
}
