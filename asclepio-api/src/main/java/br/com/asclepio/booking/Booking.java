package br.com.asclepio.booking;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.asclepio.config.DateAudit;
import br.com.asclepio.doctors.Doctor;
import br.com.asclepio.patient.Patient;

@Entity
@Table(name = "reserva")
public class Booking extends DateAudit{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="res_id")
	private Long id;
	
	@Column(name="res_titulo")
	private String title;
	
	@Column(name="res_bloqueio")
	private Boolean lock;
	
	@Column(name="cons_id")
	private Long appointment;
	
	@Column(name="res_tipo")
	private String type;
	
	@Column(name="res_descricao")
	private String description;
	
	@Column(name="res_data_inicio")
	@Temporal(TemporalType.TIMESTAMP)
	private Date start;
	
	@Column(name="res_data_termino")
	@Temporal(TemporalType.TIMESTAMP)
	private Date end;
	
	@ManyToOne
    @JoinColumn(name = "med_id")
	private Doctor doctor;
	
	@ManyToOne
    @JoinColumn(name = "pac_id")
	private Patient patient;
	
	public Booking() {
		
	}
	
	public Booking(Long id) {
		this.id = id;
	}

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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Long getAppointment() {
		return appointment;
	}

	public void setAppointment(Long appointment) {
		this.appointment = appointment;
	}

	public Date getStart() {
		return start;
	}

	public void setStart(Date start) {
		this.start = start;
	}

	public Date getEnd() {
		return end;
	}

	public void setEnd(Date end) {
		this.end = end;
	}

	public Doctor getDoctor() {
		return doctor;
	}
	
	public Long getDoctorId() {
		return doctor == null ? null :doctor.getId();
	}
	
	public Long getPatientId() {
		return patient == null ? null :patient.getId();
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}
	
	public String retrievePatientName() {
		return patient == null ? null : patient.getName();
	}
	
}
