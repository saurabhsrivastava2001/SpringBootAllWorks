package in.cg.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import in.cg.main.dto.FoodItemDto;
import in.cg.main.entities.FoodItem;
import in.cg.main.exception.ResourceNotFoundException;
import in.cg.main.service.FoodItemService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/restaurants")
public class FoodItemController {

    @Autowired
    private FoodItemService foodItemService;

    @PostMapping("/{restaurantId}/fooditems")
    @PreAuthorize("hasRole('ADMIN')")
    public FoodItem addFoodItem(
            @PathVariable int restaurantId,
            @Valid @RequestBody FoodItemDto dto) throws ResourceNotFoundException {

        return foodItemService.addFoodItem(restaurantId, dto);
    }

    @GetMapping("/{restaurantId}/fooditems")
    public List<FoodItem> getFoodItems(@PathVariable int restaurantId) {

        return foodItemService.getFoodItemsByRestaurant(restaurantId);
    }
}