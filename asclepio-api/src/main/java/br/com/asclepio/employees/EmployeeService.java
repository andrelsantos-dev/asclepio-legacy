package br.com.asclepio.employees;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

	Receptionist createRecepcionist(Receptionist x);

	Receptionist updateRecepcionist(Receptionist x);

	Optional<Receptionist> getRecepcionist(Long id);

	void deleteRecepcionist(Long id);

	List<Receptionist> getAllRecepcionist();

	Administrator createAdministrator(Administrator x);

	Administrator updateAdministrator(Administrator x);

	Optional<Administrator> getAdministrator(Long id);

	void deleteAdministrator(Long id);

	List<Administrator> getAllAdministrator();
	
}
