package com.epam.rd.autocode.assessment.appliances.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.epam.rd.autocode.assessment.appliances.model.Appliance;
import com.epam.rd.autocode.assessment.appliances.repository.ApplianceRepository;
import com.epam.rd.autocode.assessment.appliances.service.ApplianceService;

import jakarta.transaction.Transactional;

@Service
public class ApplianceServiceImpl implements ApplianceService {

	private final ApplianceRepository applianceRepository;
	
	public ApplianceServiceImpl(ApplianceRepository applianceRepository) {
		this.applianceRepository = applianceRepository;
	}
	
	@Override
	public List<Appliance> getAllAppliances() {
		return applianceRepository.findAll();
	}

	@Override
	public Optional<Appliance> getApplianceById(Long id) {
		return applianceRepository.findById(id);
	}

	@Override
	@Transactional
	public Appliance save(Appliance appliance) {
		return applianceRepository.save(appliance);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		applianceRepository.deleteById(id);
	}
}
