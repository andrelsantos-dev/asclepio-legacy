package br.com.asclepio.doctors;

import java.util.Date;
import java.util.Objects;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import br.com.asclepio.config.DateAudit;

@Entity
@Table(name = "pessoa")
@Inheritance(
	    strategy = InheritanceType.JOINED
	)
@JsonInclude(Include.NON_NULL)
public class Person extends DateAudit {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="pes_id")
	@JsonProperty("id")
	private Long id;
	
	@Column(name="pes_nome")
	@JsonProperty("nome")
	private String name;
	
	@Column(name="pes_cpf")
	@JsonProperty("cpf")
	private String cpf;
	
	@Column(name="pes_tel_celular")
	@JsonProperty("telefoneCelular")
	private String cellPhone;
	
	@Column(name="pes_tel_trabalho")
	@JsonProperty("telefoneTrabalho")
	private String workPhone;
	
	@Column(name="pes_tel_residencial")
	@JsonProperty("telefoneCasa")
	private String homePhone;
	
	@Column(name="pes_email")
	@JsonProperty("email")
	private String email;
	
	@Column(name="pes_observacao")
	@JsonProperty("observacao")
	private String observation;
	
	@Column(name="pes_dtnasc")
	@JsonProperty("dataNascimento")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
	private Date birthDate;
	
	@ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "end_id")
	@JsonProperty("endereco")
	private Address address;
	
	@Column(name="pes_ativo")
	@JsonProperty("ativo")
	private Boolean active = Boolean.TRUE;

	
	public Person() {
		// TODO Auto-generated constructor stub
	}
	
	public Person(Long id) {
		this.id = id;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getCellPhone() {
		return cellPhone;
	}

	public void setCellPhone(String cellPhone) {
		this.cellPhone = cellPhone;
	}

	public String getWorkPhone() {
		return workPhone;
	}

	public void setWorkPhone(String workPhone) {
		this.workPhone = workPhone;
	}

	public String getHomePhone() {
		return homePhone;
	}

	public void setHomePhone(String homePhone) {
		this.homePhone = homePhone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getObservation() {
		return observation;
	}

	public void setObservation(String observation) {
		this.observation = observation;
	}

	public Date getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(Date birthDate) {
		this.birthDate = birthDate;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
	
	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof Person))
			return false;
		Person other = (Person) obj;
		return Objects.equals(id, other.id);
	}

	
}
