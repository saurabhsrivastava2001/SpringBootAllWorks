package in.cg.main.services;

import java.util.List;

import in.cg.main.dto.UserDto;
import in.cg.main.entities.User;

public interface UserService {
	public String registerUser(UserDto dto);
	public String deleteUser(int id);
	public List<User> viewAll();
}
