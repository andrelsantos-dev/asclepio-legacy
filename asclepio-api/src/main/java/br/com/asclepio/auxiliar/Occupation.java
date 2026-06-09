package br.com.asclepio.auxiliar;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ocupacao")
public class Occupation {
	
	@Id
	@GeneratedValue
	@Column(name="cbo_id")
	private Long id;
	
	@Column(name="cbo_descricao")
	private String description;

	public Occupation() {
		
	}
	
	public Occupation(Long id) {
		this.id = id;
	}


	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

}
