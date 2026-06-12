package com.epam.rd.autocode.assessment.appliances.service;

import java.util.List;
import java.util.Optional;

import com.epam.rd.autocode.assessment.appliances.model.Client;

public interface ClientService {
	
	List<Client> getAllClients();
	
	Optional<Client> getClientById(Long id);
	
	Client save(Client client);
	
	void deleteById(Long id);
}
