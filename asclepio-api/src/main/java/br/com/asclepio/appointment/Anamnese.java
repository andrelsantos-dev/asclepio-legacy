package br.com.asclepio.appointment;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.asclepio.config.DateAudit;
import br.com.asclepio.doctors.Doctor;
import br.com.asclepio.patient.Patient;

@Entity
@Table(name = "anamnese")
public class Anamnese extends DateAudit{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ana_id")
	private Long id;
	
	@ManyToOne
    @JoinColumn(name = "pac_id")
	private Patient patient;
	
	@ManyToOne
    @JoinColumn(name = "med_id")
	private Doctor doctor;

	@Column(name="ana_tratamento_dois_anos", columnDefinition = "TEXT")
	private String treatmentTwoYears;
	
	@Column(name="ana_medicamentos", columnDefinition = "TEXT")
	private String medicines;

	@Column(name="ana_doente_frequente")
	private Boolean frequentPatient;

	@Lob
	@Column(name="ana_alergias", columnDefinition = "TEXT")
	private String allergies;

	@Column(name="ana_problemas_cardiacos", columnDefinition = "TEXT")
	private String heartProblems;

	@Column(name="ana_marcapasso")
	private Boolean pacemaker;

	@Enumerated(EnumType.STRING)
	@Column(name="ana_pressao")
	private BloodPressureEnum bloodPressure;

	@Column(name="ana_quadro_hemorragico", columnDefinition = "TEXT")
	private String hemorrhagicCondition;

	@Column(name="ana_disfuncao_hormonal", columnDefinition = "TEXT")
	private String hormonalDysfunction;

	@Column(name="ana_doenca_congenita", columnDefinition = "TEXT")
	private String congenitalDisease;

	@Column(name="ana_convulsoes")
	private Boolean convulsions;

	@Column(name="ana_hepatite", columnDefinition = "TEXT")
	private String hepatitis;

	@Enumerated(EnumType.STRING)
	@Column(name="ana_dor_cabeca_frequente")
	private FrequentEnum frequentHeadache;

	@Column(name="ana_cigarros")
	private Boolean smoker;

	@Column(name="ana_alguma_droga", columnDefinition = "TEXT")
	private String drugs;

	@Column(name="ana_herpes", columnDefinition = "TEXT")
	private String herpes;

	@Column(name="ana_diabetes")
	private Boolean diabetes;

	@Column(name="ana_febre_reumatica", columnDefinition = "TEXT")
	private String rheumaticFever;

	@Column(name="ana_asma", columnDefinition = "TEXT")
	private String asthma;

	@Column(name="ana_cancer", columnDefinition = "TEXT")
	private String cancer;

	public Long getDoctorId() {
		return doctor == null ? null :doctor.getId();
	}
	
	public Long getPatientId() {
		return patient == null ? null :patient.getId();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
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

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof Anamnese))
			return false;
		Anamnese other = (Anamnese) obj;
		return Objects.equals(id, other.id);
	}

}
