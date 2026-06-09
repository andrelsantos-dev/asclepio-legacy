package br.com.asclepio.patient.payload;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.com.asclepio.doctors.payload.PersonRequest;

@JsonInclude(Include.NON_NULL)
public class PatientPayload extends PersonRequest{
	
	@JsonProperty("convenio")
	private String medicalAgreement;
	
	@JsonProperty("validade_convenio")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
	private Date expirationDateMedicalAgreement;
	
	public PatientPayload() {
		
	}
	
	public PatientPayload(Long id, String name, String cellphone, Date birthDate, String cpf) {
		setId(id);
		setName(name);
		setCellPhone(cellphone);
		setBirthDate(birthDate);
		setCpf(cpf);
	}

	public String getMedicalAgreement() {
		return medicalAgreement;
	}

	public void setMedicalAgreement(String medicalAgreement) {
		this.medicalAgreement = medicalAgreement;
	}

	public Date getExpirationDateMedicalAgreement() {
		return expirationDateMedicalAgreement;
	}

	public void setExpirationDateMedicalAgreement(Date expirationDateMedicalAgreement) {
		this.expirationDateMedicalAgreement = expirationDateMedicalAgreement;
	}
	
}
