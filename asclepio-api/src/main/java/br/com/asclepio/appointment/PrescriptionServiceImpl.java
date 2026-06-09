package br.com.asclepio.appointment;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PrescriptionServiceImpl implements PrescriptionService{
	
	@Autowired
	PrescriptionDao dao;
	
	public Prescription findPrescriptionByAppointment(Long appointmentID) {
		Appointment a = new Appointment(appointmentID);
		List<Prescription> prescriptions = dao.findByAppointment(a);
		Prescription p;
		if(prescriptions.isEmpty()) {
			p = new Prescription();
			p.setAppointment(a);
		} else {
			p = prescriptions.get(0);
		}
		
		return p;
	}
	
	public List<Prescription> findByDoctorAndPatient(Long doctorID,Long patientID){
		return dao.findByDoctorAndPatient(doctorID, patientID);
	}
	
	public Prescription updatePrescription(Prescription prescription) {
		for(PrescriptionItem item: prescription.getItens()) {
			item.setPrescription(prescription);
		}
		return dao.save(prescription);
	}
	
	public Prescription createPrescription(Prescription prescription) {
		for(PrescriptionItem item: prescription.getItens()) {
			item.setPrescription(prescription);
		}
		return dao.save(prescription);
	}

}
