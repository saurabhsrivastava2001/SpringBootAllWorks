package in.cg.main.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserDto {
	 @NotBlank(message = "Name cannot be empty")
	    private String name;

	    @Email(message = "Invalid email format")
	    @NotBlank(message = "Email cannot be empty")
	    private String email;

	    @NotBlank(message = "Password cannot be empty")
	    @Size(min = 5, message = "Password must be at least 5 characters")
	    private String password;

	    @NotBlank(message = "Role is required")
	    private String role;


	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public String getRole() {
			return role;
		}

		public void setRole(String role) {
			this.role = role;
		}

		public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getPassword() {
	        return password;
	    }

	    public void setPassword(String password) {
	        this.password = password;
	    }
	public UserDto(String name, String email, String password, String role) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
	}
	public UserDto() {
		super();
	}
	
}
