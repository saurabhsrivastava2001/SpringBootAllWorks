package in.cg.main.service;

import org.springframework.data.domain.Page;
import in.cg.main.dto.RestaurantDto;
import in.cg.main.entities.Restaurant;

public interface RestaurantService {

    Restaurant addRestaurant(RestaurantDto dto);

    Page<Restaurant> getAllRestaurants(int page,int size);

}