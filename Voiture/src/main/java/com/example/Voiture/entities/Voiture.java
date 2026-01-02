package com.example.Voiture.entities;

import com.example.Voiture.models.Client;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import jakarta.persistence.ManyToOne;

/**
 * Entité JPA représentant une Voiture dans le système
 *
 * Cette classe définit la structure des données pour une voiture,
 * incluant ses caractéristiques techniques et sa relation avec un client.
 * Elle est mappée à une table de base de données via JPA/Hibernate.
 *
 * Relations :
 * - Many-to-One avec Client (chaque voiture appartient à un client)
 * - Le champ client est marqué @Transient car il n'est pas persisté
 *   directement en base (récupéré via le service Client)
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2025-12-09
 */
@Entity
public class Voiture {

    /**
     * Identifiant unique de la voiture
     * Généré automatiquement par la base de données
     */
    @Id
    @GeneratedValue
    private Long id;

    /**
     * Marque de la voiture (ex: Toyota, Renault, Peugeot)
     * Champ obligatoire pour identifier le constructeur
     */
    private String marque;

    /**
     * Numéro de matricule/immatriculation de la voiture
     * Identifiant unique au niveau national (ex: A 25 333)
     */
    private String matricule;

    /**
     * Modèle de la voiture (ex: Corolla, Megane, 301)
     * Précise la version spécifique de la marque
     */
    private String model;

    /**
     * Identifiant du client propriétaire de la voiture
     * Clé étrangère vers l'entité Client (dans le service Client)
     */
    private Long id_client;

    /**
     * Référence vers le client propriétaire
     * Non persisté en base (@Transient) car récupéré via Feign
     * Annotation @ManyToOne pour indiquer la relation JPA
     */
    @Transient
    @ManyToOne
    private Client client;

    /**
     * Constructeur par défaut requis par JPA
     */
    public Voiture() {}

    /**
     * Constructeur avec tous les paramètres
     *
     * @param id Identifiant de la voiture
     * @param marque Marque du véhicule
     * @param matricule Numéro d'immatriculation
     * @param model Modèle du véhicule
     * @param id_client ID du client propriétaire
     * @param client Objet Client (récupéré via service)
     */
    public Voiture(Long id, String marque, String matricule, String model, Long id_client, Client client) {
        this.id = id;
        this.marque = marque;
        this.matricule = matricule;
        this.model = model;
        this.id_client = id_client;
        this.client = client;
    }

    // Getters et Setters avec documentation

    /**
     * @return L'identifiant unique de la voiture
     */
    public Long getId() { return id; }

    /**
     * @param id Le nouvel identifiant de la voiture
     */
    public void setId(Long id) { this.id = id; }

    /**
     * @return La marque de la voiture
     */
    public String getMarque() { return marque; }

    /**
     * @param marque La nouvelle marque de la voiture
     */
    public void setMarque(String marque) { this.marque = marque; }

    /**
     * @return Le numéro de matricule de la voiture
     */
    public String getMatricule() { return matricule; }

    /**
     * @param matricule Le nouveau numéro de matricule
     */
    public void setMatricule(String matricule) { this.matricule = matricule; }

    /**
     * @return Le modèle de la voiture
     */
    public String getModel() { return model; }

    /**
     * @param model Le nouveau modèle de la voiture
     */
    public void setModel(String model) { this.model = model; }

    /**
     * @return L'identifiant du client propriétaire
     */
    public Long getId_client() { return id_client; }

    /**
     * @param id_client Le nouvel identifiant du client propriétaire
     */
    public void setId_client(Long id_client) { this.id_client = id_client; }

    /**
     * @return L'objet Client propriétaire (récupéré via Feign)
     */
    public Client getClient() { return client; }

    /**
     * @param client Le nouvel objet Client propriétaire
     */
    public void setClient(Client client) { this.client = client; }
}
