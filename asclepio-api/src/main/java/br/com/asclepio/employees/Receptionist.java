package br.com.asclepio.employees;

import javax.persistence.Entity;
import javax.persistence.Table;

import br.com.asclepio.doctors.Person;

@Entity
@Table(name = "recepcionista")
public class Receptionist extends Person{

	private static final long serialVersionUID = 1L;

}
