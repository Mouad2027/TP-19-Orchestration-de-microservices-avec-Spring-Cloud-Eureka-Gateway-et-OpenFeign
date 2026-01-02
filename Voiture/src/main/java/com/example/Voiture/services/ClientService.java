package com.example.Voiture.services;

import com.example.Voiture.models.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Client Feign pour la communication avec le microservice Client
 *
 * Cette interface définit un client déclaratif pour communiquer avec
 * le microservice SERVICE-CLIENT via OpenFeign. Elle permet d'effectuer
 * des appels HTTP vers le service Client sans écrire de code d'implémentation.
 *
 * Configuration :
 * - @FeignClient : Déclare ce service comme un client Feign
 * - name="SERVICE-CLIENT" : Nom du service cible enregistré dans Eureka
 *
 * Fonctionnalités :
 * - Communication inter-services transparente
 * - Load balancing automatique via Eureka
 * - Gestion des erreurs et retry automatiques
 * - Sérialisation/désérialisation JSON automatique
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2025-12-09
 */
@FeignClient(name="SERVICE-CLIENT")
public interface ClientService {
    
    /**
     * Récupère un client par son identifiant depuis le microservice Client
     *
     * Cette méthode effectue un appel HTTP GET vers l'endpoint /client/{id}
     * du service CLIENT enregistré dans Eureka. Feign gère automatiquement
     * la sérialisation de la réponse en objet Client.
     *
     * @param id Identifiant unique du client à récupérer
     * @return Client correspondant à l'ID fourni
     */
    @GetMapping(path="/client/{id}")
    Client clientById(@PathVariable Long id);
}
