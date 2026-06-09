package br.com.asclepio.auth;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.asclepio.auth.security.CurrentUser;
import br.com.asclepio.auth.security.UserPrincipal;

@RestController
@RequestMapping("/api/user")
public class UserController {
	
	@Autowired
    private UserDao userDao;
	
	@GetMapping
    public List<User> findAll(@CurrentUser UserPrincipal currentUser){
		System.out.println(currentUser.getAuthorities().toArray());
        return userDao.findAll();
    }

    @GetMapping(path = {"/{id}"})
    public ResponseEntity<User> findById(@PathVariable long id){
        return userDao.findById(id)
                .map(record -> ResponseEntity.ok().body(record)).
                orElseThrow(() -> new RuntimeException());
        
    }

}
