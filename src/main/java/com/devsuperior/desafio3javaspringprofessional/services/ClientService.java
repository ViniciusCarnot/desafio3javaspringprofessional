package com.devsuperior.desafio3javaspringprofessional.services;

import com.devsuperior.desafio3javaspringprofessional.entities.Client;
import com.devsuperior.desafio3javaspringprofessional.repositories.ClientRepository;
import com.devsuperior.desafio3javaspringprofessional.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository repo;

    @Transactional(readOnly = true)
    public Client findById(Long id) {
        Client client = repo.findById(id.intValue()).orElseThrow(() ->
                new ResourceNotFoundException("Recurso não encontrado."));
        return client;
    }

    @Transactional(readOnly = true)
    public Page<Client> findAll(Pageable pageable) {
        Page<Client> result = repo.findAll(pageable);
        return result;
    }

    @Transactional
    public Client insert(Client client) {
        return repo.save(client);
    }

    @Transactional
    public Client update(Long id, Client client) {
        Client oldClient = repo.getReferenceById(id.intValue());
        oldClient.setName(client.getName());
        oldClient.setCpf(client.getCpf());
        oldClient.setIncome(client.getIncome());
        oldClient.setBirthDate(client.getBirthDate());
        oldClient.setChildren(client.getChildren());
        return repo.save(oldClient);
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id) {
        if(!repo.existsById(id.intValue())) {
            throw new ResourceNotFoundException("Cliente não encontrado. ");
        }
        repo.deleteById(id.intValue());
    }

}
