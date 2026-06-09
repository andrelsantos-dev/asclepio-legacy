package br.com.asclepio.doctors;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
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
import br.com.asclepio.doctors.payload.DoctorRequest;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {
	
	@Autowired
	DoctorService doctorService;
	
	@PostMapping
	public ApiResponse createDoctor(@RequestBody DoctorRequest doctorRequest){
		Doctor d =  ModelParser.parser(doctorRequest);
		d = doctorService.createDoctor(d);
		
		return ApiResponse.sucessCreate(d);
	}
	
	@GetMapping
	public ApiResponse listDoctors(@RequestParam(value = "searchParam", required=false) String param){
		List<DoctorRequest> doctors = doctorService.getDoctorsToDto(param);
		
		if(StringUtils.isEmpty(param)) {
			doctors = doctorService.getDoctorsToDto();
		}else {
			doctors = doctorService.getDoctorsToDto(param);
		}
		
		return  ApiResponse.sucessGet(doctors);
	}
	
	@DeleteMapping(path = {"/{id}"})
	public ApiResponse deleteDoctor(@PathVariable Long id){
		doctorService.deleteDoctor(id);
		return new ApiResponse(true, "Removido com sucesso", null);
	}
	
	@GetMapping(path = {"/{id}"})
	public ApiResponse getDoctor(@PathVariable Long id){
		Optional<Doctor> d = doctorService.getDoctor(id);
		DoctorRequest doctorReturn = null;
		
		if(d.isPresent()) {
			doctorReturn = ModelParser.parserDoctorToDto(d.get());
		}
		
		return ApiResponse.sucessGet(doctorReturn);
	}
	
	@PutMapping(path = {"/{id}"})
	public Doctor updateDoctor(@PathVariable Long id, @RequestBody DoctorRequest doctorRequest){
		Optional<Doctor> d = doctorService.getDoctor(id);
		if(d.isPresent()) {
			Doctor doctor = d.get();
			ModelParser.dtoUpdateDoctor(doctorRequest, doctor);
			doctor = doctorService.updateDoctor(doctor);
		}
		
		return null;
	}

}
