package in.cg.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import in.cg.main.entities.User;

public interface userRepo extends JpaRepository<User,Integer>{

}
