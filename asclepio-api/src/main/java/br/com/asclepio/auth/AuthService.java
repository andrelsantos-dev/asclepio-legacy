package br.com.asclepio.auth;

import org.springframework.security.authentication.AuthenticationManager;

import br.com.asclepio.auth.payload.SignUpRequest;
import br.com.asclepio.doctors.Person;

public interface AuthService {
	static String DEFAULT_PASSWORD = "Clinica2019";
	
	boolean existsUserByUsername(String username);
	
	boolean existsUserByPerson(Person person);
	
	User createUser(Person person, String password, RoleName roleName);
	
	void changePassword(SignUpRequest dto, AuthenticationManager authenticationManager);
	
	void deleteByPerson(Person person);

}
