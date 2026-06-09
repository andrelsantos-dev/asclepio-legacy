package br.com.asclepio.auth.payload;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.com.asclepio.auth.security.UserPrincipal;

public class UserAuthenticatedResponse {
	
	@JsonProperty("id")
	private Long id;
	
	@JsonProperty("nome")
	private String name;
	
	@JsonProperty("username")
	private String username;
	
	@JsonProperty("pessoa")
	private Long personID;
	
	@JsonProperty("token")
	private String token;
	
	@JsonProperty("roles")
	private List<String> roles;
	
	public UserAuthenticatedResponse(String token, Authentication authentication) {
		this.token = token;
		UserPrincipal user = (UserPrincipal)authentication.getPrincipal();
		this.name = user.getName();
		this.username = user.getUsername();
		this.id = user.getId(); 
		this.personID = user.getPersonID();
		this.roles = user.getAuthorities().stream().map(a ->
        					a.getAuthority()
						).collect(Collectors.toList());
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getToken() {
		return token;
	}

	public List<String> getRoles() {
		return roles;
	}

	public Long getId() {
		return id;
	}

	public Long getPersonID() {
		return personID;
	}

	public String getUsername() {
		return username;
	}
	
}
