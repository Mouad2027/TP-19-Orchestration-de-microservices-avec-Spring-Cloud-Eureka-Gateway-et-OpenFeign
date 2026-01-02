package com.example.Client.repositories;

import com.example.Client.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository JPA pour l'entité Client
 *
 * Cette interface étend JpaRepository pour fournir des opérations
 * de base de données standard (CRUD) sur l'entité Client.
 * Spring Data JPA génère automatiquement l'implémentation à l'exécution.
 *
 * Opérations disponibles automatiquement :
 * - save(Client) : Sauvegarder un client
 * - findById(Long) : Trouver un client par ID
 * - findAll() : Récupérer tous les clients
 * - deleteById(Long) : Supprimer un client par ID
 * - count() : Compter le nombre de clients
 * - existsById(Long) : Vérifier l'existence d'un client
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2025-12-09
 */
@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}
