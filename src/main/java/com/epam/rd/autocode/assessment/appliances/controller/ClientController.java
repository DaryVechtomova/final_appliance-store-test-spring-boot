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

import com.epam.rd.autocode.assessment.appliances.model.Client;
import com.epam.rd.autocode.assessment.appliances.service.ClientService;

import jakarta.validation.Valid;



@Controller
@RequestMapping("/client")
public class ClientController {
	private final ClientService clientService;
	
	public ClientController(ClientService clientService) {
		this.clientService = clientService;
	}
	
	@GetMapping
	public String getAllClients(Model model) {
		List<Client> clients = clientService.getAllClients();
		model.addAttribute("clients", clients);
		return "client/clients";
	}
	
	@GetMapping("/edit/{id}")
	public String getClientById(@PathVariable Long id, Model model) {
		Client client = clientService.getClientById(id)
				.orElseThrow(()-> new IllegalArgumentException("Invalid client Id:" + id));
		
		model.addAttribute("client", client);
		return "client/newClient";
	}
	
	@GetMapping("/add")
	public String showAddForm(Model model) {
		model.addAttribute("client", new Client());
		return "client/newClient";
	}
	
	@PostMapping("/add")
	public String saveClient(@Valid @ModelAttribute Client client, BindingResult bindingResult) {
		if(bindingResult.hasErrors()) {
			return "client/newClient";
		}
		clientService.save(client);
		return "redirect:/client";
	}
	
	@GetMapping("/delete/{id}")
	public String deleteClient(@PathVariable Long id) {
		clientService.deleteById(id);
		return "redirect:/client";
	}
}
