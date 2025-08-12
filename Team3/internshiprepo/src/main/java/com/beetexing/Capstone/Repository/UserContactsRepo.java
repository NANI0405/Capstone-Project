package com.beetexing.Capstone.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.beetexing.Capstone.Entity.UserContacts;

@Repository
public interface UserContactsRepo extends MongoRepository<UserContacts, String> {
    
}
