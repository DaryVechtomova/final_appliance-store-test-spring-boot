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

import com.epam.rd.autocode.assessment.appliances.model.Manufacturer;
import com.epam.rd.autocode.assessment.appliances.service.ManufacturerService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/manufacture")
public class ManufacturerController {
    private final ManufacturerService manufacturerService;
	
	public ManufacturerController(ManufacturerService manufacturerService) {
		this.manufacturerService = manufacturerService;
	}
	
	@GetMapping
	public String getAllManufacturers(Model model) {
		List<Manufacturer> manufacturers = manufacturerService.getAllManufacturers();
		model.addAttribute("manufacturers", manufacturers);
		return "manufacture/manufacturers";
	}
	
	@GetMapping("/edit/{id}")
	public String getManufacturerById(@PathVariable Long id, Model model) {
		Manufacturer manufacturer = manufacturerService.getManufacturerById(id)
				.orElseThrow(() -> new IllegalArgumentException("Invalid manufacturer Id:" + id));
		model.addAttribute("manufacturer", manufacturer);
		return "manufacturer/newManufacturer";
	}
	
	@GetMapping("/add")
	public String showAddForm(Model model) {
		model.addAttribute("manufacturer", new Manufacturer());
		return "manufacture/newManufacturer";
	}
	
	@PostMapping("/add")
	public String saveManufacturer(@Valid @ModelAttribute Manufacturer manufacturer, BindingResult bindingResult) {
		if(bindingResult.hasErrors()) {
			return "manufacture/newManufacturer";
		}
		manufacturerService.save(manufacturer);
		return "redirect:/manufacturer";
	}
	
	@GetMapping("/delete/{id}")
	public String deleteManufacturer(@PathVariable Long id) {
		manufacturerService.deleteById(id);
		return "redirect:/manufacturer";
	}
}
