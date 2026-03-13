package in.cg.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.cg.main.entiry.User;

public interface UserRepo extends JpaRepository<User, String>{

}
