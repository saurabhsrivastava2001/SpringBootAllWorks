package in.cg.main.controllerss;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import in.cg.main.dto.UserDto;
import in.cg.main.entities.User;
import in.cg.main.services.UserService;

@RestController
public class Controller {
	
	@Autowired
	UserService us;
	@PostMapping("/register")
	public String registerUser(@RequestBody UserDto dto) {
		return us.registerUser(dto);
	}
	@GetMapping("/viewAll")
	public List<User> viewAll(){
		return us.viewAll();
	}
	@GetMapping("/user/profile")
	public String userProfile() {
		return "Welcome to profile page";
	}
	@GetMapping("/admin/dashboard")
	public String adminDashboard() {
		return "admin dashBoard";
	}
	@DeleteMapping("/admin/delete/{id}")
	public String deleteUserById(@PathVariable int id) {
		return us.deleteUser(id);
	}
	
	
}
