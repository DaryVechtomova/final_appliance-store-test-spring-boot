package com.epam.rd.autocode.assessment.appliances.service;

import java.util.List;
import java.util.Optional;

import com.epam.rd.autocode.assessment.appliances.model.Appliance;

public interface ApplianceService {
	
    List<Appliance> getAllAppliances();
    
    Optional<Appliance> getApplianceById(Long id);
    
    Appliance save(Appliance appliance);
    
    void deleteById(Long id);
}
