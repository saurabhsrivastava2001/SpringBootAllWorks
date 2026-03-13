package in.cg.main.service;

import java.util.List;

import in.cg.main.entities.User;

public interface UserService {
	public User addUser(User u);

	public List<User> getAll();
}
