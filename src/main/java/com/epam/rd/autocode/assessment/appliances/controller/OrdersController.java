package com.epam.rd.autocode.assessment.appliances.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.epam.rd.autocode.assessment.appliances.model.Orders;
import com.epam.rd.autocode.assessment.appliances.service.ApplianceService;
import com.epam.rd.autocode.assessment.appliances.service.OrderService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/order")
public class OrdersController {
    private final OrderService orderService;
    private final ApplianceService applianceService;
	
	public OrdersController(OrderService orderService, ApplianceService applianceService) {
		this.orderService = orderService;
		this.applianceService = applianceService;
	}
	
	@GetMapping
	public String getAllOrders(Model model) {
		List<Orders> orders = orderService.getAllOrders();
		model.addAttribute("order", orders);
		return "order/orders";
	}
	
	@GetMapping("/edit/{id}")
	public String getOrderById(@PathVariable Long id, Model model) {
		Orders order = orderService.getOrderById(id)
				.orElseThrow(() -> new IllegalArgumentException("Invalid order Id:" + id));
		model.addAttribute("order", order);
		return "order/editOrder";
	}
	
	@GetMapping("/add")
	public String showAddForm(Model model) {
		model.addAttribute("order", new Orders());
		return "order/newOrder";
	}
	
	@PostMapping("/add")
	public String saveOrder(@Valid @ModelAttribute Orders order, BindingResult bindingResult) {
		if(bindingResult.hasErrors()) {
			return "order/newOrder";
		}
		orderService.saveOrder(order);
		return "redirect:/orders";
	}
	
	@GetMapping("/delete/{id}")
	public String deleteOrder(@PathVariable Long id) {
		orderService.deleteOrderById(id);
		return "redirect:/orders";
	}
	
	@GetMapping("/add/choice")
	public String showChoiceAppliance(Model model) {
	    model.addAttribute("appliances", applianceService.getAllAppliances());
	    return "order/choiceAppliance";
	}
	
}
