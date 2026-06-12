package com.epam.rd.autocode.assessment.appliances.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;

import com.epam.rd.autocode.assessment.appliances.model.Orders;

public interface OrderService {
	
	List<Orders> getAllOrders();
	
	List<Orders> getOrdersByUserId(Long id);
	
	Optional<Orders> getOrderById(Long id);
	
	Orders saveOrder(Orders order);
	
	void deleteOrderById(Long id);
	
//	Orders updateOrInsert(Orders orders);
	
	Orders approveOrder(Long id);
}
