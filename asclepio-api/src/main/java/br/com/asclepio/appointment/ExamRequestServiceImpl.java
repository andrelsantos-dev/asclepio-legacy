package br.com.asclepio.appointment;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExamRequestServiceImpl implements ExamRequestService{
	
	@Autowired
	ExamRequestDao dao;
	
	public ExamRequest findExamRequestByAppointment(Long appointmentID) {
		Appointment a = new Appointment(appointmentID);
		List<ExamRequest> es = dao.findByAppointment(a);
		ExamRequest p;
		if(es.isEmpty()) {
			p = new ExamRequest();
			p.setAppointment(a);
		} else {
			p = es.get(0);
		}
		
		return p;
	}
	
	public List<ExamRequest> findByDoctorAndPatient(Long doctorID,Long patientID){
		return dao.findByDoctorAndPatient(doctorID, patientID);
	}
	
	public ExamRequest updateExamRequest(ExamRequest e) {
		for(ExamRequestItem item: e.getItens()) {
			item.setExamRequest(e);
		}
		return dao.save(e);
	}
	
	public ExamRequest createExamRequest(ExamRequest e) {
		for(ExamRequestItem item: e.getItens()) {
			item.setExamRequest(e);
		}
		return dao.save(e);
	}

}
