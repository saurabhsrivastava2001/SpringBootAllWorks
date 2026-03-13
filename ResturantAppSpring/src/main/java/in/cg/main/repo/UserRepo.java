package in.cg.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.cg.main.entities.User;

public interface UserRepo extends JpaRepository<User, Integer> {

    User findByEmail(String email);
}