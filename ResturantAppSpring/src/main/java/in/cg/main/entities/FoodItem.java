package in.cg.main.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class FoodItem {
	
	   @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String category;
	private int restaurantId;
	public FoodItem(int id, String name, String category, int resturantId) {
		super();
		this.id = id;
		this.name = name;
		this.category = category;
		this.restaurantId = resturantId;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public int getRestaurantId() {
		return restaurantId;
	}
	public void setRestaurantId(int resturantId) {
		this.restaurantId = resturantId;
	}
	public FoodItem() {
		super();
	}
	
	
}
