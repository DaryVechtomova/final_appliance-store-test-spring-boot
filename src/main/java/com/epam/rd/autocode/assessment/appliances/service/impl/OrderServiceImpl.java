package com.epam.rd.autocode.assessment.appliances.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.epam.rd.autocode.assessment.appliances.model.Orders;
import com.epam.rd.autocode.assessment.appliances.repository.OrdersRepository;
import com.epam.rd.autocode.assessment.appliances.service.OrderService;

import jakarta.transaction.Transactional;

@Service
public class OrderServiceImpl implements OrderService {

	private final OrdersRepository ordersRepository;
	
	public OrderServiceImpl(OrdersRepository ordersRepository) {
		this.ordersRepository = ordersRepository;
	}
	
	@Override
	public List<Orders> getAllOrders() {
		return ordersRepository.findAll();
	}

	@Override
	public List<Orders> getOrdersByUserId(Long id) {
		return ordersRepository.findByClientId(id);
	}

	@Override
	public Optional<Orders> getOrderById(Long id) {
		return ordersRepository.findById(id);
	}

	@Override
	@Transactional
	public Orders saveOrder(Orders order) {
		return ordersRepository.save(order);
	}

	@Override
	@Transactional
	public void deleteOrderById(Long id) {
		ordersRepository.deleteById(id);
	}
	
	@Override
	@Transactional
	public Orders approveOrder(Long id) {
		Orders order = ordersRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Order not found")) ;
		order.approve();
		return ordersRepository.save(order);
	}
}
