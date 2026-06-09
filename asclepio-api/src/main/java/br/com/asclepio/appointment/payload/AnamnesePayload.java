package br.com.asclepio.appointment.payload;

import javax.persistence.Column;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.com.asclepio.appointment.BloodPressureEnum;
import br.com.asclepio.appointment.FrequentEnum;
import br.com.asclepio.doctors.Doctor;
import br.com.asclepio.patient.Patient;

@JsonInclude(Include.NON_NULL)
public class AnamnesePayload{

	@JsonProperty("id")
	private Long id;
	
	@JsonProperty("medico")
    private Long doctor;
	
	@JsonProperty("medico_nome")
    private String doctorName;
	
	@JsonProperty("paciente")
    private Long patient;
	
	@JsonProperty("paciente_nome")
    private String patientName;

	@JsonProperty("tratamento_dois_anos")
	private String treatmentTwoYears;
	
	@JsonProperty("medicamentos")
	private String medicines;

	@JsonProperty("doente_frequente")
	private Boolean frequentPatient;

	@JsonProperty("alergias")
	private String allergies;

	@JsonProperty("problemas_cardiacos")
	private String heartProblems;

	@JsonProperty("marcapasso")
	private Boolean pacemaker;

	@JsonProperty("pressao")
	private BloodPressureEnum bloodPressure;

	@JsonProperty("quadro_hemorragico")
	private String hemorrhagicCondition;

	@JsonProperty("disfuncao_hormonal")
	private String hormonalDysfunction;

	@JsonProperty("doenca_congenita")
	private String congenitalDisease;

	@JsonProperty("convulsoes")
	private Boolean convulsions;

	@JsonProperty("hepatite")
	private String hepatitis;

	@JsonProperty("dor_cabeca_frequente")
	private FrequentEnum frequentHeadache;

	@Column(name="ana_cigarros")
	private Boolean smoker;

	@JsonProperty("alguma_droga")
	private String drugs;

	@JsonProperty("herpes")
	private String herpes;

	@JsonProperty("diabetes")
	private Boolean diabetes;

	@JsonProperty("febre_reumatica")
	private String rheumaticFever;

	@JsonProperty("asma")
	private String asthma;

	@JsonProperty("cancer")
	private String cancer;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getDoctor() {
		return doctor;
	}

	public void setDoctor(Long doctor) {
		this.doctor = doctor;
	}
	
	public Long getPatient() {
		return patient;
	}

	public void setPatient(Long patient) {
		this.patient = patient;
	}

	public String getTreatmentTwoYears() {
		return treatmentTwoYears;
	}

	public void setTreatmentTwoYears(String treatmentTwoYears) {
		this.treatmentTwoYears = treatmentTwoYears;
	}

	public String getMedicines() {
		return medicines;
	}

	public void setMedicines(String medicines) {
		this.medicines = medicines;
	}

	public Boolean getFrequentPatient() {
		return frequentPatient;
	}

	public void setFrequentPatient(Boolean frequentPatient) {
		this.frequentPatient = frequentPatient;
	}

	public String getAllergies() {
		return allergies;
	}

	public void setAllergies(String allergies) {
		this.allergies = allergies;
	}

	public String getHeartProblems() {
		return heartProblems;
	}

	public void setHeartProblems(String heartProblems) {
		this.heartProblems = heartProblems;
	}

	public Boolean getPacemaker() {
		return pacemaker;
	}

	public void setPacemaker(Boolean pacemaker) {
		this.pacemaker = pacemaker;
	}

	public BloodPressureEnum getBloodPressure() {
		return bloodPressure;
	}

	public void setBloodPressure(BloodPressureEnum bloodPressure) {
		this.bloodPressure = bloodPressure;
	}

	public String getHemorrhagicCondition() {
		return hemorrhagicCondition;
	}

	public void setHemorrhagicCondition(String hemorrhagicCondition) {
		this.hemorrhagicCondition = hemorrhagicCondition;
	}

	public String getHormonalDysfunction() {
		return hormonalDysfunction;
	}

	public void setHormonalDysfunction(String hormonalDysfunction) {
		this.hormonalDysfunction = hormonalDysfunction;
	}

	public String getCongenitalDisease() {
		return congenitalDisease;
	}

	public void setCongenitalDisease(String congenitalDisease) {
		this.congenitalDisease = congenitalDisease;
	}

	public Boolean getConvulsions() {
		return convulsions;
	}

	public void setConvulsions(Boolean convulsions) {
		this.convulsions = convulsions;
	}

	public String getHepatitis() {
		return hepatitis;
	}

	public void setHepatitis(String hepatitis) {
		this.hepatitis = hepatitis;
	}

	public FrequentEnum getFrequentHeadache() {
		return frequentHeadache;
	}

	public void setFrequentHeadache(FrequentEnum frequentHeadache) {
		this.frequentHeadache = frequentHeadache;
	}

	public Boolean getSmoker() {
		return smoker;
	}

	public void setSmoker(Boolean smoker) {
		this.smoker = smoker;
	}

	public String getDrugs() {
		return drugs;
	}

	public void setDrugs(String drugs) {
		this.drugs = drugs;
	}

	public String getHerpes() {
		return herpes;
	}

	public void setHerpes(String herpes) {
		this.herpes = herpes;
	}

	public Boolean getDiabetes() {
		return diabetes;
	}

	public void setDiabetes(Boolean diabetes) {
		this.diabetes = diabetes;
	}

	public String getRheumaticFever() {
		return rheumaticFever;
	}

	public void setRheumaticFever(String rheumaticFever) {
		this.rheumaticFever = rheumaticFever;
	}

	public String getAsthma() {
		return asthma;
	}

	public void setAsthma(String asthma) {
		this.asthma = asthma;
	}

	public String getCancer() {
		return cancer;
	}

	public void setCancer(String cancer) {
		this.cancer = cancer;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	
	public Doctor retrieveDoctor() {
		return doctor == null ? null : new Doctor(doctor);
	}
	
	public Patient retrievePatient() {
		return patient == null ? null : new Patient(patient);
	}
}
