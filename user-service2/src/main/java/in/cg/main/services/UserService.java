package in.cg.main.services;

import java.util.List;

import in.cg.main.entiry.User;

public interface UserService {
	
	User saveUser(User u);
	List<User> getAllUser();
	
	User getUser(String userId);
	
	
}
