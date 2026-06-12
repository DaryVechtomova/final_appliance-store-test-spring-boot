package com.epam.rd.autocode.assessment.appliances.service.impl;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.epam.rd.autocode.assessment.appliances.model.Client;
import com.epam.rd.autocode.assessment.appliances.repository.ClientRepository;
import com.epam.rd.autocode.assessment.appliances.service.ClientService;

import jakarta.transaction.Transactional;

@Service
public class ClientServiceImpl implements ClientService{

    private final ClientRepository clientRepository;
	
	public ClientServiceImpl(ClientRepository clientRepository) {
		this.clientRepository = clientRepository;
	}
	
	@Override
	public List<Client> getAllClients() {
		return clientRepository.findAll();
	}

	@Override
	public Optional<Client> getClientById(Long id) {
		return clientRepository.findById(id);
	}

	@Override
	@Transactional
	public Client save(Client client) {
		return clientRepository.save(client);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		clientRepository.deleteById(id);
	}
}
