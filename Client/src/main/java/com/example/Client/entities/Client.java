package com.example.Client.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité JPA représentant un Client dans le système
 *
 * Cette classe définit la structure des données pour un client,
 * incluant son identifiant unique, son nom et son âge. Elle est
 * mappée à une table de base de données via JPA/Hibernate.
 *
 * Annotations Lombok utilisées :
 * - @Data : Génère automatiquement getters, setters, toString, equals, hashCode
 * - @AllArgsConstructor : Génère un constructeur avec tous les paramètres
 * - @NoArgsConstructor : Génère un constructeur sans paramètres (requis par JPA)
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2025-12-09
 */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Client {

    /**
     * Identifiant unique du client
     * Généré automatiquement par la base de données
     */
    @Id
    @GeneratedValue
    private Long id;

    /**
     * Nom complet du client
     * Champ obligatoire pour identifier le client
     */
    private String nom;

    /**
     * Âge du client en années
     * Stocké en Float pour permettre des valeurs décimales si nécessaire
     */
    private Float age;
}
