package com.devsuperior.desafio3javaspringprofessional.services;

import com.devsuperior.desafio3javaspringprofessional.dto.ClientDTO;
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
    public ClientDTO findById(Long id) {
        Client entity = repo.findById(id.intValue()).orElseThrow(() ->
                new ResourceNotFoundException("Cliente não encontrado."));
        return new ClientDTO(entity);
    }

    @Transactional(readOnly = true)
    public Page<ClientDTO> findAll(Pageable pageable) {
        Page<Client> result = repo.findAll(pageable);
        return result.map(c -> new ClientDTO(c));
    }

    @Transactional
    public ClientDTO insert(ClientDTO dto) {
        Client entity = new Client();
        entity.setName(dto.getName());
        entity.setCpf(dto.getCpf());
        entity.setIncome(dto.getIncome());
        entity.setBirthDate(dto.getBirthDate());
        entity.setChildren(dto.getChildren());
        repo.save(entity);
        return new ClientDTO(entity);
    }

    @Transactional
    public ClientDTO update(Long id, ClientDTO dto) {
        //Client oldClient = repo.getReferenceById(id.intValue());
        Client entity = repo.findById(id.intValue()).orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));
        entity.setName(dto.getName());
        entity.setCpf(dto.getCpf());
        entity.setIncome(dto.getIncome());
        entity.setBirthDate(dto.getBirthDate());
        entity.setChildren(dto.getChildren());
        return new ClientDTO(entity);
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id) {
        if(!repo.existsById(id.intValue())) {
            throw new ResourceNotFoundException("Cliente não encontrado. ");
        }
        repo.deleteById(id.intValue());
    }

}
