package br.com.asclepio.patient;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.asclepio.auth.payload.ApiResponse;
import br.com.asclepio.doctors.ModelParser;
import br.com.asclepio.patient.payload.PatientPayload;

@RestController
@RequestMapping("/api/patient")
public class PatientController {
	
	@Autowired
	PatientService patientService;
	
	@PostMapping
	public ApiResponse create(@RequestBody PatientPayload patientDTO){
		Patient p =  ModelParser.parserDTOToPatient(patientDTO);
		p = patientService.create(p);
		
		return ApiResponse.sucessCreate(p);
	}
	
	@GetMapping
	public ApiResponse list(@RequestParam(value = "doctorID", required=false) Long doctorID){
		List<PatientPayload> patients;
		
		if(doctorID == null) {
			patients = patientService.getPatientsToDto();
		}else {
			patients = patientService.findAllPatientByDoctorRequest(doctorID);
		}
		
		return  ApiResponse.sucessGet(patients);
	}
	
	@DeleteMapping(path = {"/{id}"})
	public ApiResponse delete(@PathVariable Long id){
		patientService.delete(id);
		return ApiResponse.sucessDelete();
	}
	
	@GetMapping(path = {"/{id}"})
	public ApiResponse get(@PathVariable Long id){
		Optional<Patient> p = patientService.get(id);
		PatientPayload pReturn = null;
		
		if(p.isPresent()) {
			pReturn = ModelParser.parserPatientToDTO(p.get());
		}
		
		return ApiResponse.sucessGet(pReturn);
	}
	
	@PutMapping(path = {"/{id}"})
	public ApiResponse update(@PathVariable Long id, @RequestBody PatientPayload patientDTO){
		Optional<Patient> p = patientService.get(id);
		Patient patient = null;
		
		if(p.isPresent()) {
			patient = p.get();
			ModelParser.dtoUpdatePatient(patientDTO, patient);
			patient = patientService.update(patient);
		}
		
		return ApiResponse.sucessUpdate(patient);
	}

}
