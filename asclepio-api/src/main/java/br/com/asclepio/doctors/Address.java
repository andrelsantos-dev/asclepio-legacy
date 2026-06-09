package br.com.asclepio.doctors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import br.com.asclepio.config.DateAudit;

@Entity
@Table(name = "endereco")
@JsonInclude(Include.NON_NULL)
public class Address extends DateAudit {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="end_id")
	@JsonProperty("id")
	private Long id;
	
	@Column(name="end_cep")
	@JsonProperty("cep")
	private String cep;
	
	@Column(name="end_complemento")
	@JsonProperty("complemento")
	private String complement;
	
	@Column(name="end_numero")
	@JsonProperty("numero")
	private String number;
	
	@Column(name="end_logradouro")
	@JsonProperty("logradouro")
	private String street;
	
	@Column(name="end_bairro")
	@JsonProperty("bairro")
	private String neighborhood;
	
	@Column(name="end_cidade")
	@JsonProperty("cidade")
	private String city;
	
	@Column(name="end_estado")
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
