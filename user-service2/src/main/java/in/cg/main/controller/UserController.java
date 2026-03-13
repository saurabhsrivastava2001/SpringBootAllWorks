package in.cg.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.cg.main.entiry.User;
import in.cg.main.services.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	UserService us;
	
	@PostMapping()
	public User addUser(@RequestBody User u ) {
		return us.saveUser(u);
	}
	@GetMapping()
	public List<User> showAll(){
		return us.getAllUser();
	}
	@GetMapping("/{userId}")
	public User showUser(@PathVariable String userId) {
		return us.getUser(userId);
	}
}
