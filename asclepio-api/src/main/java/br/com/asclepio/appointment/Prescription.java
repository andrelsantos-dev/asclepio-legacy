package br.com.asclepio.appointment;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import br.com.asclepio.config.DateAudit;

@Entity
@Table(name = "prescricao")
@JsonInclude(Include.NON_NULL)
public class Prescription extends DateAudit{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="pres_id")
	@JsonProperty("id")
	private Long id;
	
	@OneToOne
    @JoinColumn(name = "cons_id")
	@JsonIgnore
	private Appointment appointment; 
	
	@Column(name="pres_descricao")
	@JsonProperty("descricao")
	private String description;
	
	@OneToMany(
    cascade = CascadeType.ALL,
        orphanRemoval = true,
        mappedBy="prescription"
    )
	@JsonProperty("itens")
    private List<PrescriptionItem> itens = new ArrayList<PrescriptionItem>();
	
	public Prescription() {
		// TODO Auto-generated constructor stub
	}
	
	public Prescription(Long id) {
		this.id = id;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Appointment getAppointment() {
		return appointment;
	}

	public void setAppointment(Appointment appointment) {
		this.appointment = appointment;
	}
	
	@JsonGetter("consulta")
	public Long getAppointmentID() {
		return appointment == null ? null : appointment.getId();
	}

	@JsonSetter("consulta")
	public void setAppointmentID(Long appointmentID) {
		this.appointment = new Appointment(appointmentID);
	}
	
	@JsonGetter("medico_nome")
	public String getDoctorName() {
		String str = appointment.getBooking() == null || appointment.getBooking().getDoctor() == null
				? null : appointment.getBooking().getDoctor().getName();
				
		return str;
	}
	
	@JsonGetter("paciente_nome")
	public String getPatientName() {
		String str = appointment.getBooking() == null || appointment.getBooking().getPatient()== null
				? null : appointment.getBooking().getPatient().getName();
				
		return str;
	}
	
	@JsonGetter("data_criacao")
	public Instant getDate(){
		return getCreatedAt();
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<PrescriptionItem> getItens() {
		return itens;
	}

	public void setItens(List<PrescriptionItem> itens) {
		this.itens = itens;
	}
	
	
}
