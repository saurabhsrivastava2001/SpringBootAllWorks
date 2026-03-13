package in.cg.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.cg.main.entities.Restaurant;

public interface RestaurantRepo extends JpaRepository<Restaurant, Integer> {


}