package com.epam.rd.autocode.assessment.appliances.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.epam.rd.autocode.assessment.appliances.model.Appliance;
import com.epam.rd.autocode.assessment.appliances.service.ApplianceService;

import jakarta.validation.Valid;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

@Controller
@RequestMapping("/appliance")
public class ApplianceController {
	private final ApplianceService applianceService;
	
	public ApplianceController(ApplianceService applianceService) {
		this.applianceService = applianceService;
	}
	
	@GetMapping
	public String getAllAppliances(Model model) {
		List<Appliance> appliances = applianceService.getAllAppliances();
		model.addAttribute("appliances", appliances);
		return "appliance/appliances";
	}
	
	@GetMapping("/edit/{id}")
	public String getApplianceById(@PathVariable Long id, Model model) {
		Appliance appliance = applianceService.getApplianceById(id)
				.orElseThrow(() -> new IllegalArgumentException("Invalid appliance Id:" + id));
		model.addAttribute("appliance", appliance);
		return "appliance/newAppliance";
	}
	
	@GetMapping("/add")
	public String showAddForm(Model model) {
		model.addAttribute("appliance", new Appliance());
		return "appliance/newAppliance";
	}
	
	@PostMapping("/add")
	public String saveAppliance(@Valid @ModelAttribute Appliance appliance, BindingResult bindingResult) {
		if(bindingResult.hasErrors()) {
			return "appliance/newAppliance";
		}
		applianceService.save(appliance);
		return "redirect:/appliance";
	}
	
	@GetMapping("/delete/{id}")
	public String deleteAppliance(@PathVariable Long id) {
		applianceService.deleteById(id);
		return "redirect:/appliance";
	}
}

