package br.com.asclepio.auth.payload;

public class SignUpRequest {
   
    private String username;


    private String password;
    
    private String check_password;
    
    private String new_password;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getCheck_password() {
		return check_password;
	}

	public void setCheck_password(String check_password) {
		this.check_password = check_password;
	}

	public String getNew_password() {
		return new_password;
	}

	public void setNew_password(String new_password) {
		this.new_password = new_password;
	}
    
}
