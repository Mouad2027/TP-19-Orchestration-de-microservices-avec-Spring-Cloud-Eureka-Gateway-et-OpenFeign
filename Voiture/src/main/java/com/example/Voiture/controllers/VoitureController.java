package com.example.Voiture.controllers;

import com.example.Voiture.entities.Voiture;
import com.example.Voiture.models.Client;
import com.example.Voiture.repositories.VoitureRepository;
import com.example.Voiture.services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des voitures
 *
 * Cette classe expose des endpoints REST pour les opérations de lecture
 * sur les entités Voiture. Elle fait partie du microservice Voiture dans
 * l'architecture microservices et communique avec le service Client via
 * OpenFeign pour enrichir les données des voitures avec leurs propriétaires.
 *
 * Endpoints exposés :
 * - GET /voitures : Récupère toutes les voitures avec leurs clients associés
 * - GET /voiture/{id} : Récupère une voiture spécifique par son ID
 * - GET /voitures/client/{clientId} : Récupère toutes les voitures d'un client
 *
 * Communication inter-services :
 * Ce contrôleur utilise ClientService (client Feign) pour récupérer
 * les informations des clients depuis le microservice Client.
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2025-12-09
 */
@RestController
public class VoitureController {
    
    /**
     * Repository pour l'accès aux données Voiture
     * Injecté automatiquement par Spring
     */
    @Autowired
    private VoitureRepository voitureRepository;
    
    /**
     * Service Feign pour communiquer avec le microservice Client
     * Permet de récupérer les informations des clients
     */
    @Autowired
    private ClientService clientService;

    /**
     * Récupère la liste de toutes les voitures avec leurs clients associés
     *
     * Cette méthode récupère toutes les voitures en base de données et enrichit
     * chaque voiture avec les informations de son client propriétaire en utilisant
     * le service Feign pour communiquer avec le microservice Client.
     *
     * Processus :
     * 1. Récupération de toutes les voitures depuis la base de données
     * 2. Pour chaque voiture, appel du service Client via Feign
     * 3. Association du client récupéré à la voiture
     *
     * @return Liste de toutes les voitures avec leurs clients associés
     */
    @GetMapping("/voitures")
    public List<Voiture> findAll() {
        List<Voiture> voitures = voitureRepository.findAll();
        voitures.forEach(voiture -> {
            voiture.setClient(clientService.clientById(voiture.getId_client()));
        });
        return voitures;
    }

    /**
     * Récupère une voiture spécifique par son identifiant avec son client
     *
     * Cette méthode recherche une voiture par son ID et enrichit les données
     * avec les informations de son client propriétaire via le service Feign.
     *
     * @param id Identifiant unique de la voiture recherchée
     * @return La voiture correspondante avec son client associé
     * @throws Exception Si aucune voiture n'est trouvée avec cet ID
     */
    @GetMapping("/voiture/{id}")
    public Voiture findById(@PathVariable Long id) throws Exception {
        Voiture voiture = voitureRepository.findById(id)
            .orElseThrow(() -> new Exception("Voiture non trouvée"));
        voiture.setClient(clientService.clientById(voiture.getId_client()));
        return voiture;
    }

    /**
     * Récupère toutes les voitures appartenant à un client spécifique
     *
     * Cette méthode filtre les voitures par l'identifiant du client et enrichit
     * chaque voiture avec les informations complètes du client propriétaire
     * en utilisant le service Feign.
     *
     * Cas d'usage :
     * - Afficher toutes les voitures d'un client donné
     * - Consultation du parc automobile d'un propriétaire
     *
     * @param clientId Identifiant unique du client
     * @return Liste des voitures appartenant au client avec leurs détails enrichis
     */
    @GetMapping("/voitures/client/{clientId}")
    public List<Voiture> findByClient(@PathVariable Long clientId) {
        List<Voiture> voitures = voitureRepository.findByIdClient(clientId);
        voitures.forEach(voiture -> {
            voiture.setClient(clientService.clientById(voiture.getId_client()));
        });
        return voitures;
    }
}
