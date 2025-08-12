package com.beetexing.Capstone.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.beetexing.Capstone.Entity.CampaignData;
import com.beetexing.Capstone.Repository.CampaignDataRepo;

@Service
public class CampaignDataService {
     @Autowired
    private CampaignDataRepo api2Repo;

    public Map<String, Object> getCampaignData(String brandId, String campaignId) {
        List<CampaignData> records = api2Repo.findAll();

        List<CampaignData> filteredRecords = records.stream()
            .filter(record -> 
                (brandId == null || brandId.equals(record.getBrandId())) &&
                (campaignId == null || campaignId.equals(record.getCampaignId()))
            )
            .collect(Collectors.toList());

        return Map.of(
            "brandId", brandId,
            "campaignId", campaignId,
            "records", filteredRecords
        );
    }

    public CampaignData postIt(String brandId, String campaignId, Map<String, Object> requestBody) {
        CampaignData record = new CampaignData();

        record.setBrandId(brandId);
        record.setCampaignId(campaignId);
        record.setCampaignUseCase((String) requestBody.get("campaignUseCase"));
        record.setAgeGated((String) requestBody.get("ageGated"));
        record.setCallToAction((String) requestBody.get("callToAction"));
        record.setCampaignDescription((String) requestBody.get("campaignDescription"));
        record.setLoanArrangement((String) requestBody.get("loanArrangement"));
        record.setEmbeddedLink((String) requestBody.get("embeddedLink"));
        record.setEmbeddedPhone((String) requestBody.get("embeddedPhone"));
        record.setExampleMessage1((String) requestBody.get("exampleMessage1"));
        record.setExampleMessage2((String) requestBody.get("exampleMessage2"));
        record.setExampleMessage3((String) requestBody.get("exampleMessage3"));
        record.setNumberPooling((String) requestBody.get("numberPooling"));
        record.setPrivacyPolicyLink(requestBody.get("privacyPolicyLink"));
        record.setSubscriberHelpKeyword((String) requestBody.get("subscriberHelpKeyword"));
        record.setSubscriberHelpMessage((String) requestBody.get("subscriberHelpMessage"));
        record.setSubscriberOptInKeyword((String) requestBody.get("subscriberOptInKeyword"));
        record.setSubscriberOptInMessage((String) requestBody.get("subscriberOptInMessage"));
        record.setSubscriberOptOutKeyword((String) requestBody.get("subscriberOptOutKeyword"));
        record.setSubscriberOptOutMessage((String) requestBody.get("subscriberOptOutMessage"));
        record.setTermsAndConditions((String) requestBody.get("termsAndConditions"));

        return api2Repo.save(record);
    }
}
