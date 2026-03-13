package in.cg.main.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.cg.main.entities.Hotel;
import in.cg.main.exceptions.ResourceNotFoundException;
import in.cg.main.repos.HotelRepo;


@Service
public class HotelServiceImpl implements HotelService{

	
	@Autowired
	HotelRepo hr;
	
	
	@Override
	public Hotel addHotel(Hotel h) {
		h.setHotelId(UUID.randomUUID().toString());
		return hr.save(h);
	}

	@Override
	public List<Hotel> viewAll() {
		return hr.findAll();
	}

	@Override
	public Hotel viewHotel(String hotelId) {
		return hr.findById(hotelId).orElseThrow(() -> new ResourceNotFoundException("user not found") );
	}

}
