package com.example.Voiture.models;

/**
 * Modèle représentant un Client dans le service Voiture
 *
 * Cette classe est un POJO (Plain Old Java Object) qui représente
 * les données d'un client récupérées depuis le microservice Client
 * via OpenFeign. Elle n'est pas une entité JPA car les clients
 * sont gérés dans leur propre microservice.
 *
 * Utilisation :
 * - Réception des données client depuis le service Client via Feign
 * - Association temporaire avec les entités Voiture pour enrichir les données
 * - Sérialisation/désérialisation JSON dans les communications inter-services
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2025-12-09
 */
public class Client {
    
    /**
     * Identifiant unique du client
     */
    private Long id;
    
    /**
     * Nom complet du client
     */
    private String nom;
    
    /**
     * Âge du client en années
     */
    private Float age;
    
    /**
     * Constructeur par défaut
     * Requis pour la désérialisation JSON
     */
    public Client() {}
    
    /**
     * Constructeur avec tous les paramètres
     *
     * @param id Identifiant unique du client
     * @param nom Nom complet du client
     * @param age Âge du client
     */
    public Client(Long id, String nom, Float age) {
        this.id = id;
        this.nom = nom;
        this.age = age;
    }
    
    // Getters et Setters
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public Float getAge() { return age; }
    public void setAge(Float age) { this.age = age; }
}
