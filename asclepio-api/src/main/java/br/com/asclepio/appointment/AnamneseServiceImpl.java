package br.com.asclepio.appointment;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.asclepio.appointment.payload.AnamnesePayload;
import br.com.asclepio.booking.payload.ModelParserBooking;
import br.com.asclepio.exception.InvalidEntityException;

@Service
public class AnamneseServiceImpl implements AnamneseService {
	
	@Autowired
	AnamneseDao anamneseDao;
	
	
	public Anamnese create(Anamnese anamnese) {
		validate(anamnese);
		return anamneseDao.save(anamnese);
	}
	
	public Anamnese update(Anamnese a) {
		return anamneseDao.save(a);
	}
	
	public Optional<Anamnese> get(Long id) {
		return anamneseDao.findById(id);
	}
	
	
	public void validate(Anamnese anamnese) {
		
		if(anamnese.getDoctor() == null) {
			throw new InvalidEntityException("Medico", null);
		}
		
		if(anamnese.getPatient() == null) {
			throw new InvalidEntityException("Paciente", null);
		}
	}

	public AnamnesePayload getAnamnese(Long doctorID, Long patientID) {
		List<Anamnese> anamneses = anamneseDao.findAnamneses(doctorID, patientID);
		AnamnesePayload a;
		if(anamneses.isEmpty()) {
			a = new AnamnesePayload();
			a.setDoctor(doctorID);
			a.setPatient(patientID);
		}else {
			a = ModelParserBooking.anamneseToDto(anamneses.get(0));
		}
		
		return a;
	}

}
