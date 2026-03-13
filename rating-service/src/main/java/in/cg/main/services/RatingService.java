package in.cg.main.services;

import java.util.List;

import org.springframework.stereotype.Service;

import in.cg.main.entities.Rating;

@Service
public interface RatingService {
	
	public Rating createRating(Rating rating);
	
	public Rating getRatingById(String ratingId);
	
	
	
	
	
	// get all ratings by user id
	
	public List<Rating> getAllRatingsByUserId(String userId);
	
	// get all ratings by hotel id
	
	public List<Rating> getAllRatingsByHotelId(String hotelId);

	public List<Rating> getAllRatings();
}
