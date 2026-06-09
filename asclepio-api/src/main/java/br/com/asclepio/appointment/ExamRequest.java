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
@Table(name = "requisicao_exame")
@JsonInclude(Include.NON_NULL)
public class ExamRequest extends DateAudit{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="rex_id")
	@JsonProperty("id")
	private Long id;
	
	@OneToOne
    @JoinColumn(name = "cons_id")
	@JsonIgnore
	private Appointment appointment; 
	
	@OneToMany(
    cascade = CascadeType.ALL,
        orphanRemoval = true,
        mappedBy="examRequest"
    )
	@JsonProperty("itens")
    private List<ExamRequestItem> itens = new ArrayList<ExamRequestItem>();

	public ExamRequest() {
		// TODO Auto-generated constructor stub
	}
	
	public ExamRequest(Long id) {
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

	public List<ExamRequestItem> getItens() {
		return itens;
	}

	public void setItens(List<ExamRequestItem> itens) {
		this.itens = itens;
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
				? null : appointment.getBooking().getDoctor().getName();
				
		return str;
	}
	
	@JsonGetter("data_criacao")
	public Instant getDate(){
		return getCreatedAt();
	}
	

}
