package br.com.asclepio.appointment;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import br.com.asclepio.auxiliar.Exam;

@Entity
@Table(name = "requisicao_exame_item")
@JsonInclude(Include.NON_NULL)
public class ExamRequestItem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="rexi_id")
	@JsonProperty("id")
	private Long id;
	
	@ManyToOne
    @JoinColumn(name = "rex_id")
	@JsonIgnore
	private ExamRequest examRequest;
	
	@ManyToOne
    @JoinColumn(name = "exa_id")
	@JsonIgnore
	private Exam exam;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ExamRequest getExamRequest() {
		return examRequest;
	}

	public void setExamRequest(ExamRequest examRequest) {
		this.examRequest = examRequest;
	}

	public Exam getExam() {
		return exam;
	}

	public void setExam(Exam exam) {
		this.exam = exam;
	}
	
	@JsonGetter("exame")
	public Long getExamID() {
		return exam == null ? null : exam.getId();
	}
	
	@JsonSetter("exame")
	public void setExamID(Long id) {
		this.exam = new Exam(id);
	}

	@JsonGetter("exame_nome")
	public String getMedicineName() {
		return exam == null ? null : exam.getDescription();
	}

	
	@JsonGetter("requisicao_exame")
	public Long getExamRequestID() {
		return examRequest == null ? null : examRequest.getId();
	}
	
	@JsonSetter("requisicao_exame")
	public void setExamRequestID(Long id) {
		this.examRequest = new ExamRequest(id);
	}
	
}
