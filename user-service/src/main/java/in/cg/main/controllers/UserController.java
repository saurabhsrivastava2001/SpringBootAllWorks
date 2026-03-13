package in.cg.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.cg.main.dto.UserDto;
import in.cg.main.entity.User;
import in.cg.main.service.UserServiceImpl;

@RestController
public class UserController {
	
	@Autowired
	UserServiceImpl usi;
	
	@PostMapping("/user/save")
	public UserDto addUser(@RequestBody UserDto dto) {
		return usi.addUser(dto);
	}
	
	@GetMapping("user/view")
	public List<User> showAll(){
		return usi.showAll();
	}
	
}	
