package br.com.asclepio.appointment;

import java.util.List;

public interface ExamRequestService {

	ExamRequest findExamRequestByAppointment(Long appointmentID);
	
	List<ExamRequest> findByDoctorAndPatient(Long doctorID,Long patientID);
	
	ExamRequest updateExamRequest(ExamRequest e);
	
	ExamRequest createExamRequest(ExamRequest e);
}
