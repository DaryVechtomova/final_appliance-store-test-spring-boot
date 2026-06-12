package com.epam.rd.autocode.assessment.appliances.service;

import java.util.List;
import java.util.Optional;

import com.epam.rd.autocode.assessment.appliances.model.Manufacturer;

public interface ManufacturerService {
    List<Manufacturer> getAllManufacturers();
    
    Optional<Manufacturer> getManufacturerById(Long id);
    
    Manufacturer save(Manufacturer manufacturer);
    
    void deleteById(Long id);
}
