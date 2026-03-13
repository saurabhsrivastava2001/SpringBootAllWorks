package in.cg.main.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import in.cg.main.entities.Hotel;

public interface HotelRepo extends JpaRepository<Hotel, String>{

}
