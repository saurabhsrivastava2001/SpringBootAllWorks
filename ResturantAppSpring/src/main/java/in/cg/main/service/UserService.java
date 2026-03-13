package in.cg.main.service;

import java.util.List;

import in.cg.main.dto.UserDto;
import in.cg.main.entities.User;

public interface UserService {
	String registerUser(UserDto dto);

	List<User> showAll();
}
