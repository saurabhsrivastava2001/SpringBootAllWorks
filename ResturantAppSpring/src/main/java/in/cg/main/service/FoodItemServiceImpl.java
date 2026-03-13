package in.cg.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.cg.main.dto.FoodItemDto;
import in.cg.main.entities.FoodItem;
import in.cg.main.entities.Restaurant;
import in.cg.main.exception.ResourceNotFoundException;
import in.cg.main.repo.FoodItemRepo;
import in.cg.main.repo.RestaurantRepo;

@Service
public class FoodItemServiceImpl implements FoodItemService {

    @Autowired
    private FoodItemRepo foodItemRepository;

    @Autowired
    private RestaurantRepo restaurantRepository;

    @Override
    public FoodItem addFoodItem(int restaurantId, FoodItemDto dto) throws ResourceNotFoundException {

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));

        FoodItem foodItem = new FoodItem();

        foodItem.setName(dto.getName());
        foodItem.setCategory(dto.getCategory());
        foodItem.setRestaurantId(restaurant.getId());

        return foodItemRepository.save(foodItem);
    }

    @Override
    public List<FoodItem> getFoodItemsByRestaurant(int restaurantId) {

        return foodItemRepository.findByRestaurantId(restaurantId);
    }
}