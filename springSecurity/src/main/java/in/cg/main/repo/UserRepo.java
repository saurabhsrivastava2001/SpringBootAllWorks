package in.cg.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.cg.main.entities.User;

@Repository
public interface UserRepo extends JpaRepository<User,Integer>{

	public User findUserByUsername(String username);

	
}
