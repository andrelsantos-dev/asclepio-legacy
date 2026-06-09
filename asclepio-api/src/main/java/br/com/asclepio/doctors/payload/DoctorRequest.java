package br.com.asclepio.doctors.payload;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.com.asclepio.auxiliar.Council;
import br.com.asclepio.auxiliar.Occupation;

@JsonInclude(Include.NON_NULL)
public class DoctorRequest extends PersonRequest{
	
	@JsonProperty("conselho")
	private Long council;
	
	@JsonProperty("ocupacao")
	private Long occupation;
	
	@JsonProperty("conselhoNome")
	private String councilName;
	
	@JsonProperty("ocupacaoNome")
	private String occupationName;
	
	@JsonProperty("registro")
	private String register;

	public DoctorRequest() {
		
	}
	
	public DoctorRequest(Long id, String occupationName, String name, String register, String cellphone) {
		setId(id);
		this.occupationName = occupationName;
		this.register = register;
		setCellPhone(cellphone);
		setName(name);
	}


	public Long getCouncil() {
		return council;
	}

	public void setCouncil(Long council) {
		this.council = council;
	}

	public Long getOccupation() {
		return occupation;
	}

	public void setOccupation(Long occupation) {
		this.occupation = occupation;
	}

	public String getRegister() {
		return register;
	}

	public void setRegister(String register) {
		this.register = register;
	}
	

	public String getCouncilName() {
		return councilName;
	}

	public void setCouncilName(String councilName) {
		this.councilName = councilName;
	}

	public String getOccupationName() {
		return occupationName;
	}

	public void setOccupationName(String occupationName) {
		this.occupationName = occupationName;
	}

	public Council retrieveCouncil() {
		return council == null ? null : new Council(council);
	}
	
	public Occupation retrieveOccupation() {
		return occupation == null ? null : new Occupation(occupation);
	}

}
