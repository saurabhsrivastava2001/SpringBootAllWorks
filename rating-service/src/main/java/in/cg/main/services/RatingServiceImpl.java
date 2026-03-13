package in.cg.main.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.cg.main.entities.Rating;
import in.cg.main.repo.RatingRepo;

@Service
public class RatingServiceImpl implements RatingService {

	@Autowired
	RatingRepo rr;
	
	@Override
	public Rating getRatingById(String ratingId) {
		
		return rr.findById(ratingId).orElseThrow(()-> new RuntimeException("Rating not found with id: "+ratingId));
	}

	@Override
	public Rating createRating(Rating rating) {
		rating.setRatingId(UUID.randomUUID().toString());
		return rr.save(rating);
	}


	@Override
	public List<Rating> getAllRatingsByHotelId(String hotelId) {

		return rr.findByHotelId(hotelId);
	}

	@Override
	public List<Rating> getAllRatingsByUserId(String userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Rating> getAllRatings() {
		return rr.findAll();
	}

}
