package in.cg.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.cg.main.dto.UserDto;
import in.cg.main.repo.UserRepo;
import in.cg.main.entity.User;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	UserRepo ur;
	@Override
	public UserDto addUser(UserDto dto) {
		// TODO Auto-generated method stub
		User u1= new User();
		u1.setName(dto.getName());
		u1.setEmail(dto.getEmail());
		u1.setCity(dto.getCity());
		ur.save(u1);
		dto.setId(u1.getId());
		return dto;	
	}
	@Override
	public List<User> showAll() {
		return ur.findAll();
	}
	
	
}
