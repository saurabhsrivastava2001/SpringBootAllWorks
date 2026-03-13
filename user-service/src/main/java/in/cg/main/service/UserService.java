package in.cg.main.service;

import java.util.List;

import in.cg.main.dto.UserDto;
import in.cg.main.entity.User;

public interface UserService {
	public UserDto addUser(UserDto dto);
	public List<User> showAll();
}
