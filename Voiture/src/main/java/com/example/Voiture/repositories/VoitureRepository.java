package com.example.Voiture.repositories;

import com.example.Voiture.entities.Voiture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository JPA pour l'entité Voiture
 *
 * Cette interface étend JpaRepository pour fournir des opérations
 * de base de données standard (CRUD) sur l'entité Voiture.
 * Spring Data JPA génère automatiquement l'implémentation à l'exécution.
 *
 * Opérations disponibles automatiquement :
 * - save(Voiture) : Sauvegarder une voiture
 * - findById(Long) : Trouver une voiture par ID
 * - findAll() : Récupérer toutes les voitures
 * - deleteById(Long) : Supprimer une voiture par ID
 * - count() : Compter le nombre de voitures
 * - existsById(Long) : Vérifier l'existence d'une voiture
 *
 * Requêtes personnalisées :
 * - findByIdClient : Récupérer toutes les voitures d'un client spécifique
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2025-12-09
 */
@Repository
public interface VoitureRepository extends JpaRepository<Voiture, Long> {
    
    /**
     * Récupère toutes les voitures appartenant à un client spécifique
     *
     * Cette méthode utilise une requête JPQL personnalisée pour filtrer
     * les voitures par l'identifiant du client propriétaire.
     *
     * @param clientId Identifiant unique du client
     * @return Liste des voitures appartenant au client
     */
    @Query("SELECT v FROM Voiture v WHERE v.id_client = :clientId")
    List<Voiture> findByIdClient(@Param("clientId") Long clientId);
}
