package in.cg.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.cg.main.entity.Order;

@Repository
public interface OrderRepo extends JpaRepository<Order, Long>{

}
