package in.cg.main.services;

import java.util.List;

import in.cg.main.entities.Hotel;

public interface HotelService {
	public Hotel addHotel(Hotel h);
	public List<Hotel> viewAll();
	public Hotel viewHotel(String hotelId);
}
