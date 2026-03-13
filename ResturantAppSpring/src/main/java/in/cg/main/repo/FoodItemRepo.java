package in.cg.main.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.cg.main.entities.*;

public interface FoodItemRepo extends JpaRepository<FoodItem, Integer> {

	 List<FoodItem> findByRestaurantId(int restaurantId);
}