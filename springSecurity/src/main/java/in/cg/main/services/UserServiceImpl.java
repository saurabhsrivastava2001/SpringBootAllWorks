package in.cg.main.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import in.cg.main.dto.UserDto;
import in.cg.main.entities.User;
import in.cg.main.repo.UserRepo;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	UserRepo ur;
	@Autowired
	PasswordEncoder passwordEncoder;
	@Override
	public String registerUser(UserDto dto) {
		System.out.println(dto.getUsername());
		User U=new User();
		U.setUsername(dto.getUsername());
		U.setPassword(passwordEncoder.encode(dto.getPassword()));
		U.setRole(dto.getRole());
		ur.save(U);
		System.out.println(U.getUsername());
		return U.getUsername()+" User register successFully";
	}
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public String deleteUser(int id) {
		ur.deleteById(id);
		return "user deleted successfully";
	}
	@Override
	public List<User> viewAll() {
		return ur.findAll();
	}

}
