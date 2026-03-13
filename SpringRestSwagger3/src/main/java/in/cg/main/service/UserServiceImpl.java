package in.cg.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.cg.main.entities.User;
import in.cg.main.repo.UserRepo;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	UserRepo ur;
	
	@Override
	public User addUser(User u) {
		return  ur.save(u);
	}
	@Override
	public List<User> getAll() {
		return ur.findAll();
	}
}
