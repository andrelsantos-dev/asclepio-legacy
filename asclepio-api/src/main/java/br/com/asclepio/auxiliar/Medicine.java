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
@Table(name = "medicamento")
@JsonInclude(Include.NON_NULL)
public class Medicine {
	
	@Id
	@GeneratedValue
	@Column(name="rem_id")
	@JsonProperty(value="id")
	private Long id;
	
	@Column(name="rem_nome_generico")
	@JsonProperty(value="nome_generico")
	private String genericName;
	
	@Column(name="rem_nome_fabrica")
	@JsonProperty(value="nome_fabrica")
	private String factoryName;
	
	@Column(name="rem_fabricante")
	@JsonProperty(value="fabricante")
	private String manufacturer;
	
	@Column(name="rem_ativo")
	@JsonProperty(value="ativo")
	private Boolean active;
	
	public Medicine() {
		// TODO Auto-generated constructor stub
	}
	
	public Medicine(Long id) {
		this.id = id;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getGenericName() {
		return genericName;
	}

	public void setGenericName(String genericName) {
		this.genericName = genericName;
	}

	public String getFactoryName() {
		return factoryName;
	}

	public void setFactoryName(String factoryName) {
		this.factoryName = factoryName;
	}

	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

}
