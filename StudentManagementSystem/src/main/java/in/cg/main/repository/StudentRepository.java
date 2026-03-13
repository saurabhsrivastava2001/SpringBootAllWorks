package in.cg.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.cg.main.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
