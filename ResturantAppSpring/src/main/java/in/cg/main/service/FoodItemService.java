package in.cg.main.service;
import java.util.List;

import in.cg.main.dto.FoodItemDto;
import in.cg.main.entities.FoodItem;
import in.cg.main.exception.ResourceNotFoundException;
public interface FoodItemService {

    List<FoodItem> getFoodItemsByRestaurant(int restaurantId);

	FoodItem addFoodItem(int restaurantId, FoodItemDto dto) throws ResourceNotFoundException;

}