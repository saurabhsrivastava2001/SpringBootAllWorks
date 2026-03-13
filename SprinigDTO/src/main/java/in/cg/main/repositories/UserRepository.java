package in.cg.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.cg.main.entities.*;

@Repository
public interface UserRepository extends JpaRepository<User,Integer>{

	 boolean existsByEmail(String email);
	
}
