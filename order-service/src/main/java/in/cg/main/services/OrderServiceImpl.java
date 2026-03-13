package in.cg.main.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.cg.main.dto.OrderDto;
import in.cg.main.entity.Order;
import in.cg.main.repo.OrderRepo;


@Service
public class OrderServiceImpl implements OrderService{
	
	@Autowired
	OrderRepo or;
	
	@Override
	public OrderDto addOrder(OrderDto dto) {
		Order o1=new Order();
		o1.setOrderDate(dto.getOrderDate());
		System.out.println(dto.getOrderDate());
		o1.setTotalPrice(dto.getTotalPrice());
		or.save(o1);
		return dto;
	}
	@Override
	public List<Order> viewOrder(){
		return or.findAll();
	}
}
