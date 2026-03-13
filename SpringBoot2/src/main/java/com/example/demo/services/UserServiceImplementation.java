package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.User;
import com.example.demo.repo.UserRepo;

@Service
public class UserServiceImplementation implements UserService{
	
	@Autowired
	UserRepo ur;
	
	@Override
	public User addUserDetails(User u) {
		return ur.save(u);
	}
	@Override
	public List<User> getAllUserDetails() {
		return ur.findAll();
	}
	@Override
	public Optional<User> getUserDetailsById(int id) {
		return ur.findById(id);
	}
	@Override
	public User updateUserDetails(int id, User u) {
		User existingUser=ur.findById(id).get();
		if(existingUser!=null) {
			return ur.save(existingUser);
		}
		return null;
	}
	 @Override
	    public User deleteUser(int id) {
		 Optional<User> existingUserOpt=ur.findById(id);
			if(existingUserOpt.isPresent()) {
				User existingUser=existingUserOpt.get();
				ur.deleteById(id);
				return existingUser;
			}
			return null;
	    }
}
