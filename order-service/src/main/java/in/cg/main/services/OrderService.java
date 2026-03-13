package in.cg.main.services;

import java.util.List;

import in.cg.main.dto.OrderDto;
import in.cg.main.entity.Order;

public interface OrderService {
	public OrderDto addOrder(OrderDto dto);

	List<Order> viewOrder();
}
