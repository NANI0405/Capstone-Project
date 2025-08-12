package com.beetexing.Capstone.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.beetexing.Capstone.Entity.CampaignData;

@Repository
public interface CampaignDataRepo extends MongoRepository<CampaignData, String>{
    
}
