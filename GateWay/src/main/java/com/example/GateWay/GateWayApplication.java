package com.example.GateWay;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Application principale de la passerelle API (API Gateway)
 *
 * Cette classe représente le point d'entrée de la passerelle API qui agit
 * comme un point d'entrée unique pour tous les clients des microservices.
 * La passerelle route les requêtes vers les services appropriés et peut
 * appliquer des politiques transversales comme l'authentification,
 * l'autorisation, le logging, etc.
 *
 * Fonctionnalités principales :
 * - Routage intelligent des requêtes vers les microservices
 * - Découverte automatique des services via Eureka
 * - Load balancing entre les instances de services
 * - Gestion centralisée des politiques de sécurité
 * - Monitoring et métriques des requêtes
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2025-12-09
 */
@EnableDiscoveryClient
@SpringBootApplication
public class GateWayApplication {

	/**
	 * Point d'entrée principal de l'application Gateway
	 *
	 * Cette méthode initialise et démarre la passerelle API en utilisant
	 * Spring Boot et Spring Cloud Gateway. Elle configure automatiquement
	 * tous les composants nécessaires pour le routage et la découverte de services.
	 *
	 * @param args Arguments de ligne de commande (non utilisés dans cette application)
	 */
	public static void main(String[] args) {
		SpringApplication.run(GateWayApplication.class, args);
	}

}
