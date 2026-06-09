package br.com.asclepio.auth;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.asclepio.doctors.Person;

public interface UserDao extends JpaRepository<User, Long>{
	
	Optional<User> findById(Long id);
	
    List<User> findByIdIn(List<Long> userIds);

    Optional<User> findByUsername(String username);

    Boolean existsByUsername(String username);
    
    Boolean existsByUsernameAndPassword(String username, String password);

    Boolean existsByPerson(Person person);
    
    List<User> findByPerson(Person person);

}
