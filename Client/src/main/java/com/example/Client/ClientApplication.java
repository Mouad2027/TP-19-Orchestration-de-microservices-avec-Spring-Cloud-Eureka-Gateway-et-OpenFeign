package com.example.Client;

import com.example.Client.entities.Client;
import com.example.Client.repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

/**
 * Application principale du service Client
 *
 * Cette classe représente le microservice de gestion des clients dans
 * l'architecture microservices. Le service fournit des opérations CRUD
 * pour les entités Client et s'enregistre automatiquement auprès du
 * serveur Eureka pour la découverte de services.
 *
 * Fonctionnalités principales :
 * - Gestion des clients (CRUD operations)
 * - Enregistrement automatique auprès d'Eureka
 * - Initialisation de données de test au démarrage
 * - Exposition d'APIs REST pour les opérations client
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2025-12-09
 */
@EnableDiscoveryClient
@SpringBootApplication
public class ClientApplication {

	/**
	 * Point d'entrée principal de l'application Client
	 *
	 * Cette méthode initialise et démarre le microservice Client en utilisant
	 * Spring Boot. Elle configure automatiquement tous les composants
	 * nécessaires pour les opérations CRUD et l'enregistrement Eureka.
	 *
	 * @param args Arguments de ligne de commande (non utilisés dans cette application)
	 */
	public static void main(String[] args) {
		SpringApplication.run(ClientApplication.class, args);
	}

	/**
	 * Bean CommandLineRunner pour l'initialisation de la base de données
	 *
	 * Cette méthode crée et configure un bean qui s'exécute au démarrage
	 * de l'application pour initialiser la base de données H2 avec des
	 * données de test. Utile pour les démonstrations et les tests.
	 *
	 * @param clientRepository Repository pour l'accès aux données Client
	 * @return CommandLineRunner configuré pour l'initialisation
	 */
	@Bean
	CommandLineRunner initialiserBaseH2(ClientRepository clientRepository) {
		return args -> {
			// Création et sauvegarde des clients de test
			clientRepository.save(new Client(null, "Rabab SELIMANI", 23f));
			clientRepository.save(new Client(null, "Amal RAMI", 22f));
			clientRepository.save(new Client(null, "Samir SAFI", 22f));
		};
	}

}
