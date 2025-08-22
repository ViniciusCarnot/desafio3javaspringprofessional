package com.devsuperior.desafio3javaspringprofessional.repositories;

import com.devsuperior.desafio3javaspringprofessional.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Integer> {

}
