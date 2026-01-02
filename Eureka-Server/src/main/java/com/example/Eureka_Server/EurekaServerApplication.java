package com.example.Eureka_Server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Application principale du serveur Eureka pour la découverte de services
 *
 * Cette classe représente le point d'entrée de l'application Eureka Server,
 * qui agit comme un serveur de découverte de services dans une architecture
 * de microservices. Le serveur Eureka permet aux services de s'enregistrer
 * et de découvrir d'autres services de manière dynamique.
 *
 * Fonctionnalités principales :
 * - Serveur de découverte de services Netflix Eureka
 * - Enregistrement automatique des microservices
 * - Découverte dynamique des services par les clients
 * - Interface web de monitoring des services enregistrés
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2025-12-09
 */
@EnableEurekaServer
@SpringBootApplication
public class EurekaServerApplication {

	/**
	 * Point d'entrée principal de l'application Eureka Server
	 *
	 * Cette méthode initialise et démarre le serveur Eureka en utilisant
	 * Spring Boot. Elle configure automatiquement tous les composants
	 * nécessaires pour le fonctionnement du serveur de découverte.
	 *
	 * @param args Arguments de ligne de commande (non utilisés dans cette application)
	 */
	public static void main(String[] args) {
		SpringApplication.run(EurekaServerApplication.class, args);
	}

}
