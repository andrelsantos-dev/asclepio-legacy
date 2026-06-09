package br.com.asclepio.patient;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import br.com.asclepio.doctors.Person;

@Entity
@Table(name = "paciente")
public class Patient extends Person{
	private static final long serialVersionUID = 1L;
	
	@Column(name="pac_convenio")
	private String medicalAgreement;
	
	@Column(name="pac_data_expiracao_convenio")
	private Date expirationDateMedicalAgreement;
	
	public Patient() {
		// TODO Auto-generated constructor stub
	}
	
	public Patient(Long id) {
		setId(id);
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
