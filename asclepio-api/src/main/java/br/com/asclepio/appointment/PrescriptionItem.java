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
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import br.com.asclepio.auxiliar.Medicine;

@Entity
@Table(name = "prescricao_item")
public class PrescriptionItem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="prei_id")
	@JsonProperty("id")
	private Long id;
	
	@ManyToOne
    @JoinColumn(name = "pres_id")
	@JsonIgnore
	private Prescription prescription; 
	
	@ManyToOne
    @JoinColumn(name = "rem_id")
	@JsonIgnore
	private Medicine medicine; 
	
	@Column(name="prei_unidade")
	@JsonProperty("unidade")
	private String unity;
	
	@Column(name="prei_posologia")
	@JsonProperty("posologia")
	private String dosage;
	
	@Column(name="prei_quantidade")
	@JsonProperty("quantidade")
	private Integer amount;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Prescription getPrescription() {
		return prescription;
	}

	public void setPrescription(Prescription prescription) {
		this.prescription = prescription;
	}

	public Medicine getMedicine() {
		return medicine;
	}

	public void setMedicine(Medicine medicine) {
		this.medicine = medicine;
	}

	public String getUnity() {
		return unity;
	}

	public void setUnity(String unity) {
		this.unity = unity;
	}

	public String getDosage() {
		return dosage;
	}

	public void setDosage(String dosage) {
		this.dosage = dosage;
	}

	public Integer getAmount() {
		return amount;
	}

	public void setAmount(Integer amount) {
		this.amount = amount;
	}
	
	@JsonGetter("medicamento")
	public Long getMedicineID() {
		return medicine == null ? null : medicine.getId();
	}
	
	@JsonGetter("medicamento_nome")
	public String getMedicineName() {
		return medicine == null ? null : medicine.getGenericName();
	}

	@JsonSetter("medicamento")
	public void setMedicineID(Long id) {
		this.medicine = new Medicine(id);
	}
	
	@JsonGetter("prescricao")
	public Long getPrescriptionID() {
		return prescription == null ? null : prescription.getId();
	}
	
	@JsonSetter("prescricao")
	public void setPrescriptionID(Long id) {
		this.prescription = new Prescription(id);
	}

}
