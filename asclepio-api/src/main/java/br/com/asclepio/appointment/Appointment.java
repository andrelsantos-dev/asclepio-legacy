package br.com.asclepio.appointment;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import br.com.asclepio.booking.Booking;
import br.com.asclepio.config.DateAudit;

/**
 * @author andre
 *
 */
@Entity
@Table(name = "consulta")
public class Appointment extends DateAudit{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="cons_id")
	@JsonProperty("id")
	private Long id;
	
	@OneToOne
    @JoinColumn(name = "res_id")
	@JsonIgnore
	private Booking booking;
	
	@Column(name="cons_sintomas", columnDefinition = "TEXT")
	@JsonProperty("sintomas")
	private String symptoms;
	
	@Column(name="cons_motivo_consulta", columnDefinition = "TEXT")
	@JsonProperty("motivo_consulta")
	private String reasonAppointment;

	@Column(name="cons_consideracoes_gerais", columnDefinition = "TEXT")
	@JsonProperty("consideracoes_gerais")
	private String generalConsiderations;
	
	public Appointment() {
		// TODO Auto-generated constructor stub
	}
	
	public Appointment(Long id) {
		this.id = id;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Booking getBooking() {
		return booking;
	}

	public void setBooking(Booking booking) {
		this.booking = booking;
	}

	public String getSymptoms() {
		return symptoms;
	}

	public void setSymptoms(String symptoms) {
		this.symptoms = symptoms;
	}

	public String getReasonAppointment() {
		return reasonAppointment;
	}

	public void setReasonAppointment(String reasonAppointment) {
		this.reasonAppointment = reasonAppointment;
	}

	public String getGeneralConsiderations() {
		return generalConsiderations;
	}

	public void setGeneralConsiderations(String generalConsiderations) {
		this.generalConsiderations = generalConsiderations;
	}
	
	@JsonGetter("reserva")
	public Long getBookingID() {
		return isBookingNull() ? null : booking.getId();
	}

	@JsonSetter("reserva")
	public void setBookingID(Long bookingID) {
		this.booking = new Booking(bookingID);
	}
	
	@JsonGetter("paciente")
	public Long getPatient() {
		return isBookingNull() ? null : booking.getPatientId();
	}
	
	@JsonGetter("medico")
	public Long getDoctor() {
		return isBookingNull() ? null : booking.getDoctorId();
	}
	
	private boolean isBookingNull(){
		return booking == null;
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
		if (!(obj instanceof Appointment))
			return false;
		Appointment other = (Appointment) obj;
		return Objects.equals(id, other.id);
	}
	
	
}
