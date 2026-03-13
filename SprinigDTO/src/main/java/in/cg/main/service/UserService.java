package in.cg.main.service;

import java.util.List;
import java.util.Optional;

import in.cg.main.dto.UserDto;

public interface UserService {
	UserDto createUser(UserDto dto);

    List<UserDto> getAllUserData();
}
