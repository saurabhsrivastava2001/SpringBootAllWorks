package in.cg.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import in.cg.main.entities.Hotel;
import in.cg.main.services.HotelServiceImpl;

@RestController
@RequestMapping("/hotels")
public class HotelController {
	
	@Autowired
	HotelServiceImpl hsi;
	
	@PostMapping()
	public Hotel addHotel(@RequestBody Hotel h) {
		return hsi.addHotel(h);
	}
	@GetMapping()
	public List<Hotel> getHotels(){
		return hsi.viewAll()
;	}
	
	@GetMapping("/{hotelId}")
	public Hotel getHotel(@PathVariable String hotelId) {
		return hsi.viewHotel(hotelId);
	}
}
