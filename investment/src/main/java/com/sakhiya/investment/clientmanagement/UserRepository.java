package com.sakhiya.investment.clientmanagement;

import java.util.UUID;

import org.springframework.data.repository.ListCrudRepository;

public interface UserRepository extends ListCrudRepository <User, UUID>{

    //Check if a user exists by username
    //Find a client by username (from User class)
    
//Security / Validation Queries
//Check if a username is already taken

//Check if an email is already registered

//Verify if a client exists for login purposes    




}


