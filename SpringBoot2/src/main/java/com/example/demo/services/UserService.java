package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import com.example.demo.entities.User;

public interface UserService {
	public User addUserDetails(User u);
	public List<User> getAllUserDetails();
	public Optional<User> getUserDetailsById(int id);
	public User updateUserDetails(int id,User u);
	public User deleteUser(int id);
}
