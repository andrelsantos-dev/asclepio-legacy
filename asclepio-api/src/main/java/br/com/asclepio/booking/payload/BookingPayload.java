package br.com.asclepio.booking.payload;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.com.asclepio.doctors.Doctor;
import br.com.asclepio.patient.Patient;

@JsonInclude(Include.NON_NULL)
public class BookingPayload {

	@JsonProperty("id")
	private Long id;
	
	@JsonProperty("bloqueio")
	private Boolean lock;
	
	@JsonProperty("tipo")
	private String tipo;
	
	@JsonProperty("title")
	private String title;
	
	@JsonProperty("descricao")
	private String description;
	
	@JsonProperty("consulta")
	private Long consulta;
	
	@JsonProperty("start")
	private Date start;
	
	@JsonProperty("inicio")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
	private Date startTime;
	
	@JsonProperty("termino")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
	private Date endTime;
	
	@JsonProperty("end")
	private Date end;
	
	@JsonProperty("medico")
	private Long doctor;
	
	@JsonProperty("medico_nome")
	private String doctorName;
	
	@JsonProperty("paciente")
	private Long patient;
	
	@JsonProperty("paciente_nome")
	private String patientName;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Boolean getLock() {
		return lock;
	}

	public void setLock(Boolean lock) {
		this.lock = lock;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getStart() {
		return start;
	}

	public void setStart(Date start) {
		this.start = start;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getEndTime() {
		return endTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public Date getEnd() {
		return end;
	}

	public void setEnd(Date end) {
		this.end = end;
	}

	public Long getDoctor() {
		return doctor;
	}

	public void setDoctor(Long doctor) {
		this.doctor = doctor;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public Long getPatient() {
		return patient;
	}

	public void setPatient(Long patient) {
		this.patient = patient;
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
