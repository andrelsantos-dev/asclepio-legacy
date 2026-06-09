package br.com.asclepio.auxiliar;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@Entity
@Table(name = "exame")
@JsonInclude(Include.NON_NULL)
public class Exam {

	@Id
	@GeneratedValue
	@Column(name="exa_id")
	@JsonProperty(value="id")
	private Long id;
	
	@Column(name="exa_codigo")
	@JsonProperty(value="codigo")
	private String code;
	
	@Column(name="exa_descricao")
	@JsonProperty(value="descricao")
	private String description;
	
	public Exam() {
		// TODO Auto-generated constructor stub
	}
	
	public Exam(Long id) {
		this.id = id;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}
