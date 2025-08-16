package com.sakhiya.investment.clientmanagement;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import javax.xml.crypto.Data;

import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;

public interface ClientRepository extends ListCrudRepository<Client, UUID> {
    // Get all clients by first name / last name
    List<Client> listClient(String firstName, String surname);

    // Search Queries
    Client findByClientId(UUID clientId);

    // Find a client by username (from User class)
    // Optional means in case this returns null and surname does not exists
    Optional<Client> findBySurname(String surname);

    // Delete a client by ID
    void deleteByClientId(UUID clientId);

    // Search clients by partial email match (e.g., contains “gmail”)
    List<Client> findByEmailContaining(String emailServer);

    // Find clients created within a date range
    List<Client> findByCreatedAtBetween(LocalDate start, LocalDate end);


    // Get clients by status (active, inactive)
    List<Client> findByActive(Boolean isActive);


    // Aggregation queries
    // Count total number of clients
    @Query(value = "Select Count(*) from Client")
    //After count all clients, return a long value
    long countAllClients();

    /**
     * Counts the number of clients whose 'active' field is set to true.
     * @return the number of active clients
     */
    @Query("SELECT COUNT(c) FROM Client c WHERE c.active = true")
    long countActiveClients();


    /*Pageable is a Spring Data JPA interface used for pagination and sorting. It allows you to:
Limit the number of results returned (like SQL’s LIMIT) 
 iSSUE I HAD, JPQL does not support LIMIT 10.i HAD TO Use Pageable for limiting results in Spring Data JPA.
   */
      // Get the latest registered clients (e.g., last 10)

 @Query(" SELECT c FROM Client ORDER BY c.registeredDate DESC")
List<Client> findByLatestTenCreated(Pageable pageable );


}
