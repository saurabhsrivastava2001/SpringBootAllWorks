package in.cg.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

import in.cg.main.entities.Rating;

@Repository
public interface RatingRepo extends JpaRepository<Rating, String> {
	
	// get all ratings by user id
	public List<Rating> findByUserId(String userId);
	
	// get all ratings by hotel id
	public List<Rating> findByHotelId(String hotelId);
}
