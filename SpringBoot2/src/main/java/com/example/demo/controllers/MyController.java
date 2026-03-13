package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.User;
import com.example.demo.services.UserService;

@RestController // controller +response body-> send it in json format
public class MyController {
	
	@Autowired
	private UserService us;
	
	@PostMapping("/register")
	public User createUser(@RequestBody User u1) {
		return us.addUserDetails(u1);
	}
	@GetMapping("/users")
	public List<User> displayAllUserDetails(){
		return us.getAllUserDetails();
	}
	@GetMapping("/user/{id}")
	public User displayUser(@PathVariable int id) {
		return us.getUserDetailsById(id).orElse(null);
	}
	@PutMapping("/update/{id}")
	public User updateUser(@PathVariable int id , @RequestBody User u1) {
		return us.updateUserDetails(id, u1);
	}
	@DeleteMapping("/delete/{id}")
	    public User deleteUser(@PathVariable int id) {
	        return us.deleteUser(id);
	    }

}
