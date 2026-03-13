package in.cg.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.cg.main.entities.User;
import in.cg.main.service.UserServiceImpl;

@RestController
public class MyController {
	@Autowired
	UserServiceImpl usi;
	
	@PostMapping("/add")
	public User addUser(@RequestBody User u) {
		return usi.addUser(u);
	}
	@GetMapping("/users")
	public List<User> getAll(){
		return usi.getAll();
	}
	
}
