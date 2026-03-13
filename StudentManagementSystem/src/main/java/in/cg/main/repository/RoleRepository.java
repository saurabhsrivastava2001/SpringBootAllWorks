package in.cg.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.cg.main.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}
