package com.epam.rd.autocode.assessment.appliances.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.epam.rd.autocode.assessment.appliances.model.Manufacturer;
import com.epam.rd.autocode.assessment.appliances.repository.ManufacturerRepository;
import com.epam.rd.autocode.assessment.appliances.service.ManufacturerService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
public class ManufacturerServiceImpl implements ManufacturerService{

	private final ManufacturerRepository manufacturerRepository;
	
	public ManufacturerServiceImpl(ManufacturerRepository manufacturerRepository) {
        this.manufacturerRepository = manufacturerRepository;
    }
	
	@Override
	public List<Manufacturer> getAllManufacturers() {
		return manufacturerRepository.findAll();
	}

	@Override
	public Optional<Manufacturer> getManufacturerById(Long id) {
		return manufacturerRepository.findById(id);
	}

	@Override
	@Transactional
	public Manufacturer save(Manufacturer manufacturer) {
		return manufacturerRepository.save(manufacturer);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		manufacturerRepository.deleteById(id);
	}
	
}
