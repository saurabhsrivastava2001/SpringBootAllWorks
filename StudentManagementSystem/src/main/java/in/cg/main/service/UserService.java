package in.cg.main.service;

import in.cg.main.dto.UserRegistrationDto;
import in.cg.main.entity.User;

import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    User save(UserRegistrationDto registrationDto);
}
