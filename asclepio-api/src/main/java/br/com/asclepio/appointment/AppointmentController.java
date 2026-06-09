package br.com.asclepio.appointment;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.asclepio.auth.payload.ApiResponse;

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {
	
	@Autowired
	AppointmentService appointmentService;
	
	@Autowired
	PrescriptionService prescriptionService;
	
	@Autowired
	ExamRequestService examRequestService;
	
	@PostMapping
	public ApiResponse createAppointment(
			@RequestParam(value = "booking", required=false) Long bookingID,
			@RequestBody Appointment appointment) {
		Appointment a = null;
		
		if(bookingID != null) {
			a = appointmentService.createByBooking(bookingID);
		}else {
			a = null;
		}
		
		return ApiResponse.sucessCreate(a);
	}
	
	@PutMapping
	public ApiResponse updateAppointment(@RequestBody Appointment appointment) {
		appointment = appointmentService.updateAppointment(appointment);
		return ApiResponse.sucessUpdate(appointment);
	}
	
	
	@GetMapping("/{id}")
	public ApiResponse getAppointment(@PathVariable Long id) {
		Optional<Appointment> o = appointmentService.findById(id);
		ApiResponse r;
		
		if(o.isPresent()) {
			r = ApiResponse.sucessGet(o.get());
		}else {
			r = ApiResponse.erro("Objeto não encontrado");
		}
		
		return r;
	}
	
	@GetMapping("/prescription")
	public ApiResponse getPrescription(@RequestParam(value = "appointment", required=false) Long appointment,
			@RequestParam(value = "doctorID", required=false) Long doctorID,
			@RequestParam(value = "patientID", required=false) Long patientID) {
		ApiResponse r;
		
		if(appointment != null) {
			Prescription p = prescriptionService.findPrescriptionByAppointment(appointment);
			r = ApiResponse.sucessGet(p);
		} else if(doctorID != null && patientID != null) {
			List<Prescription> ps = prescriptionService.findByDoctorAndPatient(doctorID, patientID);
			r = ApiResponse.sucessGet(ps);
		} else {			
			r = ApiResponse.erro("Objeto não encontrado");
		}
		
		return r;
	}
	
	@PutMapping("/prescription")
	public ApiResponse updatePrescription(@RequestBody Prescription p) {
		p = prescriptionService.updatePrescription(p);
		return ApiResponse.sucessUpdate(p);
	}
	
	@PostMapping("/prescription")
	public ApiResponse createPrescription(@RequestBody Prescription p) {
		p = prescriptionService.createPrescription(p);
		return ApiResponse.sucessUpdate(p);
	}
	
	
	//Exam Request
	
	@GetMapping("/examRequest")
	public ApiResponse getExamRequest(@RequestParam(value = "appointment", required=false) Long appointment,
			@RequestParam(value = "doctorID", required=false) Long doctorID,
			@RequestParam(value = "patientID", required=false) Long patientID) {
		ApiResponse r;
		
		if(appointment != null) {
			ExamRequest p = examRequestService.findExamRequestByAppointment(appointment);
			r = ApiResponse.sucessGet(p);
		} else if(doctorID != null && patientID != null) {
			List<ExamRequest> ps = examRequestService.findByDoctorAndPatient(doctorID, patientID);
			r = ApiResponse.sucessGet(ps);
		} else {			
			r = ApiResponse.erro("Objeto não encontrado");
		}
		
		return r;
	}
	
	@PutMapping("/examRequest")
	public ApiResponse updateExamRequest(@RequestBody ExamRequest p) {
		p = examRequestService.updateExamRequest(p);
		return ApiResponse.sucessUpdate(p);
	}
	
	@PostMapping("/examRequest")
	public ApiResponse createExamRequest(@RequestBody ExamRequest p) {
		p = examRequestService.createExamRequest(p);
		return ApiResponse.sucessUpdate(p);
	}
	
}
