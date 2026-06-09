package br.com.asclepio.appointment;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.asclepio.appointment.payload.AnamnesePayload;
import br.com.asclepio.auth.payload.ApiResponse;
import br.com.asclepio.booking.payload.ModelParserBooking;

@RestController
@RequestMapping("/api/anamnese")
public class AnamneseController {
	
	@Autowired
	AnamneseService service;
	
	@PostMapping
	public ApiResponse createBooking(@RequestBody AnamnesePayload dto){
		Anamnese a =  ModelParserBooking.dtoToAnamnese(dto);
		a = service.create(a);
		dto.setId(a.getId()); 

		return ApiResponse.sucessCreate(dto);
	}
	
	@GetMapping(path = {"/{doctorID}/{patientID}"})
	public ApiResponse getAnamneses(@PathVariable("doctorID") Long doctorID, @PathVariable("patientID") Long patientID){
		AnamnesePayload dto = service.getAnamnese(doctorID, patientID);
		
		return ApiResponse.sucessGet(dto);
	}
	
	@PutMapping(path = {"/{id}"})
	public ApiResponse update(@PathVariable Long id, @RequestBody AnamnesePayload dto){
		Optional<Anamnese> o = service.get(id);
		Anamnese anamnese = null;
		
		if(o.isPresent()) {
			anamnese = o.get();
			ModelParserBooking.dtoUpdateAnamnese(dto, anamnese);
			service.update(anamnese);
		}
		
		return ApiResponse.sucessUpdate(dto);
	}

}
