package in.cg.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import in.cg.main.dto.RestaurantDto;
import in.cg.main.entities.Restaurant;
import in.cg.main.repo.RestaurantRepo;


@Service
public class RestaurantServiceImpl implements RestaurantService {

    @Autowired
    private RestaurantRepo restaurantRepository;

    @Override
    public Restaurant addRestaurant(RestaurantDto dto) {

        Restaurant restaurant = new Restaurant();

        restaurant.setName(dto.getName());
        restaurant.setLocation(dto.getLocation());
        restaurant.setRating(dto.getRating());

        return restaurantRepository.save(restaurant);
    }

    @Override
    public Page<Restaurant> getAllRestaurants(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return restaurantRepository.findAll(pageable);
    }
    
}