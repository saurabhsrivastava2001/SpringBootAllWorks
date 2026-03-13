package in.cg.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.cg.main.entities.Rating;
import in.cg.main.services.RatingServiceImpl;

@RestController
@RequestMapping("/ratings")
public class RatingController {
	
	@Autowired
	RatingServiceImpl rsi;
	
	@PostMapping()
	public Rating  createRating(@RequestBody Rating rating) {
		return rsi.createRating(rating);
	}
	
	@GetMapping()
	public List<Rating> getAll(){
		return rsi.getAllRatings();
	}
	
	@GetMapping("/hotels/{hotelId}")
	public List<Rating> getAllRatingByHoteId(@PathVariable String hotelId){
		return rsi.getAllRatingsByHotelId(hotelId);
	}
	
	@GetMapping("/users/{userId}")
	public List<Rating> getAllRatingsByUserId(@PathVariable String userId) {
		return rsi.getAllRatingsByUserId(userId);
	}

}
