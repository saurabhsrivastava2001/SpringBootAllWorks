package in.cg.main.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import in.cg.main.dto.UserDto;
import in.cg.main.entities.User;
import in.cg.main.repo.UserRepo;


@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepo userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public String registerUser(UserDto dto) {

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        String encodedPassword = passwordEncoder.encode(dto.getPassword());
        user.setPassword(encodedPassword);

        user.setRole(dto.getRole());

        userRepository.save(user);

        return "User registered successfully";
    }

	@Override
	public List<User> showAll() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	
}