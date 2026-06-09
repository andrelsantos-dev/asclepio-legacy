package br.com.asclepio.doctors.payload;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AddressRequest {

	@JsonProperty("id")
	private Long id;

	@JsonProperty("cep")
	private String cep;
	
	@JsonProperty("complemento")
	private String complement;
	
	@JsonProperty("numero")
	private String number;
	
	@JsonProperty("logradouro")
	private String street;
	
	@JsonProperty("bairro")
	private String neighborhood;
	
	@JsonProperty("cidade")
	private String city;
	
	@JsonProperty("estado")
	private String state;

	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public String getComplement() {
		return complement;
	}

	public void setComplement(String complement) {
		this.complement = complement;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getNeighborhood() {
		return neighborhood;
	}

	public void setNeighborhood(String neighborhood) {
		this.neighborhood = neighborhood;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}
	
	
}
