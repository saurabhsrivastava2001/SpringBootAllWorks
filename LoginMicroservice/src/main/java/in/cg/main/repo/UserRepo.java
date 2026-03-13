package in.cg.main.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import in.cg.main.entity.User;

public interface UserRepo extends JpaRepository<User, Long> {

    User findByUsername(String username);
}