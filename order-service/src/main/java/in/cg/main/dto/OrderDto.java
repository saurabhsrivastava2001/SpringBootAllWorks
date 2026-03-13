package in.cg.main.dto;

public class OrderDto {
	private String orderDate;
	
	private Double totalPrice;

	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public Double getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(Double totalPrice) {
		this.totalPrice = totalPrice;
	}

	public OrderDto(String orderDate, Double totalPrice) {
		super();
		this.orderDate = orderDate;
		this.totalPrice = totalPrice;
	}
	public OrderDto() {
		// TODO Auto-generated constructor stub
	}
}
