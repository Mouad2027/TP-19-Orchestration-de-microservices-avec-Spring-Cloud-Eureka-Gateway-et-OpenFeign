package com.example.Client.controllers;

import com.example.Client.entities.Client;
import com.example.Client.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des clients
 *
 * Cette classe expose des endpoints REST pour les opérations
 * de lecture sur les entités Client. Elle fait partie du
 * microservice Client dans l'architecture microservices.
 *
 * Endpoints exposés :
 * - GET /clients : Récupère tous les clients
 * - GET /client/{id} : Récupère un client par son ID
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2025-12-09
 */
@RestController
public class ClientController {

    /**
     * Repository pour l'accès aux données Client
     * Injecté automatiquement par Spring
     */
    @Autowired
    ClientRepository clientRepository;

    /**
     * Récupère la liste de tous les clients
     *
     * @return Liste de tous les clients en base de données
     */
    @GetMapping("/clients")
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    /**
     * Récupère un client spécifique par son identifiant
     *
     * @param id Identifiant unique du client recherché
     * @return Le client correspondant à l'ID fourni
     * @throws Exception Si aucun client n'est trouvé avec cet ID
     */
    @GetMapping("/client/{id}")
    public Client findById(@PathVariable Long id) throws Exception {
        return clientRepository.findById(id)
            .orElseThrow(() -> new Exception("Client non trouvé"));
    }
}
