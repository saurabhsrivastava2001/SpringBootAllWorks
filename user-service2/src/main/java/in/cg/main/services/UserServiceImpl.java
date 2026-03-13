package in.cg.main.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.cg.main.entiry.User;
import in.cg.main.exceptions.ResourceNotFoundException;
import in.cg.main.repo.UserRepo;

@Service
public class UserServiceImpl implements UserService {

	
	@Autowired
	UserRepo ur;
		
	@Override
	public User saveUser(User u) {
		u.setUserId(UUID.randomUUID().toString());;
		return ur.save(u);
	}

	@Override
	public List<User> getAllUser() {
		return ur.findAll();
	}

	@Override
	public User getUser(String userId) {
	
		return ur.findById(userId).orElseThrow(()-> new ResourceNotFoundException());
	}

}
