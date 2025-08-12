package com.beetexing.Capstone.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import com.beetexing.Capstone.Entity.Stage;
import com.beetexing.Capstone.Entity.Status;
import com.beetexing.Capstone.Entity.StageSummary;
import com.beetexing.Capstone.Entity.UserContacts;
import com.beetexing.Capstone.Repository.UserContactsRepo;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class UserContactsService {
    @Autowired
    private UserContactsRepo apiRepository;

    public Map<String, Integer> getAllApis() {
        long count = apiRepository.count();
        Map<String, Integer> response = new HashMap<>();
        response.put("arr_pending", 0);
        response.put("customers_pending", (int) count);
        response.put("users_pending", 0);
        response.put("customers_approved", 0);

        return response;
    }

    public List<StageSummary> getTcrStages() {
        List<UserContacts> records = apiRepository.findAll();
        int total = records.size();

        int accountCreated = 0;
        int leadCreated = 0;
        int applicationSubmitted = 0;
        int applicationApproved = 0;
        int useCaseDeclared = 0;
        int numberOfUsersDeclared = 0;
        int applicationDrafted = 0;
        int privacyPolicyReviewed = 0;
        int termsOfServiceReviewed = 0;
        int optInForms = 0;
        int applicationDenied = 0;
        int applicationPendingWebsiteUpdates = 0;
        int applicationResubmitted = 0;

        for (UserContacts record : records) {
            if (record.getStatus() != null) {
                if (isStageTrue(record.getStatus().getAccountCreated())) accountCreated++;
                if (isStageTrue(record.getStatus().getLeadCreated())) leadCreated++;
                if (isStageTrue(record.getStatus().getApplicationSubmitted())) applicationSubmitted++;
                if (isStageTrue(record.getStatus().getApplicationApproved())) applicationApproved++;
                if (isStageTrue(record.getStatus().getUseCaseDeclared())) useCaseDeclared++;
                if (isStageTrue(record.getStatus().getNumberOfUsersDeclared())) numberOfUsersDeclared++;
                if (isStageTrue(record.getStatus().getApplicationDrafted())) applicationDrafted++;
                if (isStageTrue(record.getStatus().getPrivacyPolicyReviewed())) privacyPolicyReviewed++;
                if (isStageTrue(record.getStatus().getTermsOfServiceReviewed())) termsOfServiceReviewed++;
                if (isStageTrue(record.getStatus().getOptInForms())) optInForms++;
                if (isStageTrue(record.getStatus().getApplicationDenied())) applicationDenied++;
                if (isStageTrue(record.getStatus().getApplicationPendingWebsiteUpdates())) applicationPendingWebsiteUpdates++;
                if (isStageTrue(record.getStatus().getApplicationResubmitted())) applicationResubmitted++;
            }
        }

        List<StageSummary> result = new ArrayList<>();
        result.add(new StageSummary("Account Created", accountCreated, calculatePercentage(accountCreated, total)));
        result.add(new StageSummary("Lead Created", leadCreated, calculatePercentage(leadCreated, total)));
        result.add(new StageSummary("Application Submitted", applicationSubmitted, calculatePercentage(applicationSubmitted, total)));
        result.add(new StageSummary("Application Approved", applicationApproved, calculatePercentage(applicationApproved, total)));
        result.add(new StageSummary("Use Case Declared", useCaseDeclared, calculatePercentage(useCaseDeclared, total)));
        result.add(new StageSummary("Number of Users Declared", numberOfUsersDeclared, calculatePercentage(numberOfUsersDeclared, total)));
        result.add(new StageSummary("Application Drafted", applicationDrafted, calculatePercentage(applicationDrafted, total)));
        result.add(new StageSummary("Privacy Policy Reviewed", privacyPolicyReviewed, calculatePercentage(privacyPolicyReviewed, total)));
        result.add(new StageSummary("Terms of Service Reviewed", termsOfServiceReviewed, calculatePercentage(termsOfServiceReviewed, total)));
        result.add(new StageSummary("Opt-In Forms", optInForms, calculatePercentage(optInForms, total)));
        result.add(new StageSummary("Application Denied", applicationDenied, calculatePercentage(applicationDenied, total)));
        result.add(new StageSummary("Application Pending Website Updates", applicationPendingWebsiteUpdates, calculatePercentage(applicationPendingWebsiteUpdates, total)));
        result.add(new StageSummary("Application Resubmitted", applicationResubmitted, calculatePercentage(applicationResubmitted, total)));

        return result;
    }   

    private boolean isStageTrue(Stage stage) {
        if (stage == null || stage.getValue() == null) return false;

        Object val = stage.getValue();

        if (val instanceof Boolean) {
            return (Boolean) val;
        } else if (val instanceof Integer) {
            return ((Integer) val) == 1;
        } else if (val instanceof String) {
            return Boolean.parseBoolean((String) val);
        }
        return false;
    }

    private double calculatePercentage(int count, int total) {
        if (total == 0) return 0;
        return Math.round((count * 100.0 / total) * 100.0) / 100.0;
    }

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<UserContacts> getRecords(int page, int per_page) {
        Query query = new Query();
        int pagenum = (page<=0)?0:page-1;

        Pageable pageable = PageRequest.of(pagenum, per_page);
        query.with(pageable);

        query.fields()
            .include("id")
            .include("contact_user_id")
            .include("firstname")
            .include("lastname")
            .include("personalPhone")
            .include("website")
            .include("timestamp")
            .include("consentGiven")
            .include("cspId")
            .include("status")
            .include("brandId")
            .include("campaignAppId")
            .include("summary")
            .include("email")
            .include("tcr_assignee_name")
            .include("webmaster_email_draft")
            .include("applicationStatus");


        return mongoTemplate.find(query, UserContacts.class, "Firstapi");
    }

    public UserContacts getRecordById(String id)
    {
        return apiRepository.findById(id).orElse(null);
    }

    @Autowired
    private ObjectMapper objectMapper;

    public Map<String, Object> updateRecord(String recordId, Map<String, Object> updates)
    {
        List<String> updateFields = new ArrayList<>();
        UserContacts record = apiRepository.findById(recordId).orElse(null);
        if(updates.containsKey("email"))
        {
            record.setEmail(updates.get("email").toString());
            updateFields.add("email");
        }
        if (updates.containsKey("tcr_assignee_name"))
        {
            record.setTcrAssigneeName(updates.get("tcr_assignee_name").toString());
            updateFields.add("tcr_assignee_name");
        }
        if (updates.containsKey("status")) 
        {
            Object statusObj = updates.get("status");
            Status status = objectMapper.convertValue(statusObj, Status.class);
            record.setStatus(status);
            updateFields.add("status");
        }
        if(updates.containsKey("personalPhone"))
        {
            record.setPersonalPhone(updates.get("personalPhone").toString());
            updateFields.add("personalPhone");
        }

        apiRepository.save(record);

        Map<String, Object> response = new HashMap<>();
        response.put("Success", true);
        response.put("Message", "Record updated successfully");
        response.put("UpdatedFields", updateFields);

        return response;
    }
}
