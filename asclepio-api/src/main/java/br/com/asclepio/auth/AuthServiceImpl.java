package br.com.asclepio.auth;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import br.com.asclepio.auth.payload.SignUpRequest;
import br.com.asclepio.doctors.Person;
import br.com.asclepio.exception.AppException;

@Service
public class AuthServiceImpl implements AuthService{
	
	@Autowired
	UserDao userDao;
	
	@Autowired
    RoleDao roleDao;
	
	@Autowired
    PasswordEncoder passwordEncoder;
	
	public boolean existsUserByUsername(String username) {
		return userDao.existsByUsername(username);
	}
	
	public boolean existsUserByPerson(Person person) {
		return userDao.existsByPerson(person);
	}
	
	public void deleteByPerson(Person person) {
		List<User> users = userDao.findByPerson(person);
		if(!users.isEmpty()) {
			userDao.delete(users.get(0));
		}
	}
	
	public User createUser(Person person, String password, RoleName roleName) {
		String passwordEncoded = passwordEncoder.encode(password);
		String username = person.getCpf();
		
		User user = new User(username, person, passwordEncoded);
		
		Role userRole = roleDao.findByName(roleName)
                .orElseThrow(() -> new AppException("User Role not set."));
		
		user.setRoles(Collections.singleton(userRole));
		
		return userDao.save(user);
	}
	
	public void changePassword(SignUpRequest dto, AuthenticationManager authenticationManager) {
		if(StringUtils.isEmpty(dto.getPassword()) && 
		   StringUtils.isEmpty(dto.getCheck_password()) &&
		   StringUtils.isEmpty(dto.getUsername()) && 
		   StringUtils.isEmpty(dto.getNew_password())) {
			throw new AppException("Todos os campos são Obrigatorios");  
		}
		
		if(!dto.getCheck_password().equals(dto.getNew_password())) {
			throw new AppException("Confirmação de senha divergente");
		}
		
		try {
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(
							dto.getUsername(),
							dto.getPassword()
							)
					);			
		}catch(Exception e) {
			throw new AppException("Usuario/senha nao encontrado");
		}
		
		String newPasswordEncoded = passwordEncoder.encode(dto.getNew_password());
		
		Optional<User> o = userDao.findByUsername(dto.getUsername());
		
		User user = o.get();
		user.setPassword(newPasswordEncoded);
		
		userDao.save(user);
	}
}
