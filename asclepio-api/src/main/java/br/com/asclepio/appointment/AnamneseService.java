package br.com.asclepio.appointment;

import java.util.Optional;

import br.com.asclepio.appointment.payload.AnamnesePayload;

public interface AnamneseService {
	
	Anamnese create(Anamnese anamnese);
	
	AnamnesePayload getAnamnese(Long doctorID, Long patientID);
	
	Anamnese update(Anamnese a);
	
	Optional<Anamnese> get(Long id); 

}
