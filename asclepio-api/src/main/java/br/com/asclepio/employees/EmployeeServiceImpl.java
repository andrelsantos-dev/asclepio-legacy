package br.com.asclepio.employees;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import br.com.asclepio.auth.AuthService;
import br.com.asclepio.auth.RoleName;
import br.com.asclepio.doctors.Person;
import br.com.asclepio.exception.InvalidEntityException;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	RecepcionistDao recepcionistDao;
	
	@Autowired
	AdministratorDao administratorDao;
	
	@Autowired
	AuthService authService;
	
	public Receptionist createRecepcionist(Receptionist x) {
		validate(x);
		if(authService.existsUserByUsername(x.getCpf())) {
			throw new InvalidEntityException("Cpf já cadastrado");
		}
		x = recepcionistDao.save(x);
		authService.createUser(x, AuthService.DEFAULT_PASSWORD, RoleName.ROLE_RECEPCIONIST);
		return x;
	}

	public Receptionist updateRecepcionist(Receptionist x) {
		validate(x);
		return recepcionistDao.save(x);
	}

	public Optional<Receptionist> getRecepcionist(Long id) {
		return recepcionistDao.findById(id);
	}

	public void deleteRecepcionist(Long id) {
		recepcionistDao.deleteById(id);
		
	}

	public List<Receptionist> getAllRecepcionist() {
		return recepcionistDao.findAll();
	}
	
	
	public Administrator createAdministrator(Administrator x) {
		validate(x);
		if(authService.existsUserByUsername(x.getCpf())) {
			throw new InvalidEntityException("Cpf já cadastrado");
		}
		x = administratorDao.save(x);
		authService.createUser(x, AuthService.DEFAULT_PASSWORD, RoleName.ROLE_ADMIN);
		return x;
	}

	public Administrator updateAdministrator(Administrator x) {
		validate(x);
		return administratorDao.save(x);
	}

	public Optional<Administrator> getAdministrator(Long id) {
		return administratorDao.findById(id);
	}

	public void deleteAdministrator(Long id) {
		administratorDao.deleteById(id);
		
	}

	public List<Administrator> getAllAdministrator() {
		return administratorDao.findAll();
	}
	
	public void validate(Person p) {
		
		if(!StringUtils.hasText(p.getCpf())) {
			throw new InvalidEntityException("CPF", null);
		}
		
		if(!StringUtils.hasText(p.getName())) {
			throw new InvalidEntityException("Nome", null);
		}
		
		if(!StringUtils.hasText(p.getCellPhone())) {
			throw new InvalidEntityException("Celular", null);
		}
		
	}

}
