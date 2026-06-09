package br.com.asclepio.doctors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.asclepio.auxiliar.Council;
import br.com.asclepio.auxiliar.Occupation;

@Entity
@Table(name = "medico")
public class Doctor extends Person{
	private static final long serialVersionUID = 1L;	

	@ManyToOne
    @JoinColumn(name = "cons_id")
	private Council council;
	
	@ManyToOne
    @JoinColumn(name = "cbo_id")
	private Occupation occupation;
	
	@Column(name="med_registro")
	private String register;
	

	public Doctor() {
		// TODO Auto-generated constructor stub
	}
	
	public Doctor(Long id) {
		setId(id);
	}
	
	public Council getCouncil() {
		return council;
	}

	public void setCouncil(Council council) {
		this.council = council;
	}

	public Occupation getOccupation() {
		return occupation;
	}

	public void setOccupation(Occupation occupation) {
		this.occupation = occupation;
	}

	public String getRegister() {
		return register;
	}

	public void setRegister(String register) {
		this.register = register;
	}
	
	
}
