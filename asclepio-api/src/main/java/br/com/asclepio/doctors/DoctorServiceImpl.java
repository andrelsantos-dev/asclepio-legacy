package br.com.asclepio.doctors;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import br.com.asclepio.auth.AuthService;
import br.com.asclepio.auth.RoleName;
import br.com.asclepio.doctors.payload.DoctorRequest;
import br.com.asclepio.exception.InvalidEntityException;

@Service
public class DoctorServiceImpl implements DoctorService{
	@Autowired
	DoctorDao doctorDao;
	
	@Autowired
	AuthService authService;

	@Override
	public Doctor createDoctor(Doctor doctor) {
		validateDoctor(doctor);
		if(authService.existsUserByUsername(doctor.getCpf())){
			throw new InvalidEntityException("Cpf já cadastrado");
		}
		Doctor d = doctorDao.save(doctor);
		authService.createUser(d, AuthService.DEFAULT_PASSWORD, RoleName.ROLE_DOCTOR);
		return d;
	}

	@Override
	public Doctor updateDoctor(Doctor doctor) {
		Doctor d = doctorDao.save(doctor);
		return d;
	}

	@Override
	public void deleteDoctor(Long id) {
		Optional<Doctor> o = doctorDao.findById(id);
		
		if(o.isPresent()) {
			Doctor doctor = o.get();
			authService.deleteByPerson(doctor);
			try {
				doctorDao.deleteById(id);
			} catch (Exception e) {
				doctor.setActive(Boolean.FALSE);
				doctorDao.save(doctor);
			}
		}
	}

	@Override
	public List<Doctor> getDoctors() {
		return doctorDao.findByActiveTrue();
	}
	
	@Override
	public Optional<Doctor> getDoctor(Long id) {
		return doctorDao.findById(id);
	}

	@Override
	public List<DoctorRequest> getDoctorsToDto() {
		return doctorDao.findAllDoctorRequest();
	}

	@Override
	public List<DoctorRequest> getDoctorsToDto(String param) {
		return doctorDao.findDoctorRequestByParam(param);
	}
	
	public void validateDoctor(Doctor doctor) {
		
		if(!StringUtils.hasText(doctor.getCpf())) {
			throw new InvalidEntityException("CPF", null);
		}
		
		if(!StringUtils.hasText(doctor.getName())) {
			throw new InvalidEntityException("Nome", null);
		}
		
		if(!StringUtils.hasText(doctor.getCellPhone())) {
			throw new InvalidEntityException("Celular", null);
		}
		
		if(doctor.getCouncil() == null) {
			throw new InvalidEntityException("Conselho", null);
		}
		
		if(doctor.getOccupation() == null) {
			throw new InvalidEntityException("Ocupação", null);
		}
	}
}
