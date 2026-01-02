package com.example.Voiture;

import com.example.Voiture.entities.Voiture;
import com.example.Voiture.models.Client;
import com.example.Voiture.repositories.VoitureRepository;
import com.example.Voiture.services.ClientService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

/**
 * Application principale du service Voiture
 *
 * Cette classe représente le microservice de gestion des voitures dans
 * l'architecture microservices. Le service gère les entités Voiture,
 * communique avec le service Client via Feign, et s'enregistre auprès
 * du serveur Eureka pour la découverte de services.
 *
 * Fonctionnalités principales :
 * - Gestion des voitures (CRUD operations)
 * - Communication avec le service Client via Feign
 * - Enregistrement automatique auprès d'Eureka
 * - Initialisation de données de test avec récupération de clients
 * - Exposition d'APIs REST pour les opérations voiture
 *
 * Annotations :
 * - @EnableFeignClients : Active les clients Feign pour la communication inter-services
 * - @EnableDiscoveryClient : Active la découverte de services via Eureka
 * - @SpringBootApplication : Configuration Spring Boot automatique
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2025-12-09
 */
@EnableFeignClients
@EnableDiscoveryClient
@SpringBootApplication
public class VoitureApplication {

	/**
	 * Point d'entrée principal de l'application Voiture
	 *
	 * Cette méthode initialise et démarre le microservice Voiture en utilisant
	 * Spring Boot. Elle configure automatiquement tous les composants
	 * nécessaires pour les opérations CRUD et la communication inter-services.
	 *
	 * @param args Arguments de ligne de commande (non utilisés dans cette application)
	 */
	public static void main(String[] args) {
		SpringApplication.run(VoitureApplication.class, args);
	}

	/**
	 * Bean CommandLineRunner pour l'initialisation de la base de données
	 *
	 * Cette méthode crée et configure un bean qui s'exécute au démarrage
	 * de l'application pour initialiser la base de données H2 avec des
	 * données de test. Elle démontre également la communication inter-services
	 * en récupérant des clients depuis le service Client via Feign.
	 *
	 * @param voitureRepository Repository pour l'accès aux données Voiture
	 * @param clientService Service Feign pour communiquer avec le service Client
	 * @return CommandLineRunner configuré pour l'initialisation
	 */
	@Bean
	CommandLineRunner initialiserBaseH2(VoitureRepository voitureRepository, ClientService clientService) {
		return args -> {
			// Récupération des clients depuis le service Client via Feign
			Client c1 = clientService.clientById(2L);
			Client c2 = clientService.clientById(1L);

			// Affichage des informations des clients récupérés
			System.out.println("**************************");
			System.out.println("Id est :" + c2.getId());
			System.out.println("Nom est :" + c2.getNom());
			System.out.println("**************************");
			System.out.println("**************************");
			System.out.println("Id est :" + c1.getId());
			System.out.println("Nom est :" + c1.getNom());
			System.out.println("Age est :" + c1.getAge());
			System.out.println("**************************");

			// Création et sauvegarde des voitures de test
			Voiture v1 = new Voiture();
			v1.setMarque("Toyota");
			v1.setMatricule("A 25 333");
			v1.setModel("Corolla");
			v1.setId_client(1L);
			v1.setClient(c2);

			Voiture v2 = new Voiture();
			v2.setMarque("Renault");
			v2.setMatricule("B 6 3456");
			v2.setModel("Megane");
			v2.setId_client(1L);
			v2.setClient(c2);

			Voiture v3 = new Voiture();
			v3.setMarque("Peugeot");
			v3.setMatricule("A 55 4444");
			v3.setModel("301");
			v3.setId_client(2L);
			v3.setClient(c1);

			// Sauvegarde des voitures en base de données
			voitureRepository.save(v1);
			voitureRepository.save(v2);
			voitureRepository.save(v3);
		};
	}

}
