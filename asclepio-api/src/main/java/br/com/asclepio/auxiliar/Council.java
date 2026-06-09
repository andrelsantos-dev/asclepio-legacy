package br.com.asclepio.auxiliar;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "conselho")
public class Council {
	@Id
	@GeneratedValue
	@Column(name="cons_id")
	private Long id;
	
	@Column(name="cons_sigla")
	private String initials;
	
	@Column(name="cons_descricao")
	private String description;

	public Council() {
		
	}
	
	public Council(Long id) {
		this.id = id;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getInitials() {
		return initials;
	}

	public void setInitials(String initials) {
		this.initials = initials;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
}
