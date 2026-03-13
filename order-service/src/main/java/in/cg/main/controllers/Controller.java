package in.cg.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.cg.main.dto.OrderDto;
import in.cg.main.entity.Order;
import in.cg.main.services.OrderServiceImpl;

@RestController
public class Controller {
	
	@Autowired
	OrderServiceImpl osi;
	
	@PostMapping("/order/add")
	public OrderDto addOrder(@RequestBody OrderDto dto ) {
		return osi.addOrder(dto);
	}
	
	@GetMapping("/order/view")
	public List<Order> viewAll(){
		return osi.viewOrder();
	}

}
