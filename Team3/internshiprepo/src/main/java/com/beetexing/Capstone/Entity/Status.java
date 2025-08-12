package com.beetexing.Capstone.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Status information containing various stages of the application process")
public class Status {
    @Schema(description = "Account creation stage")
    private Stage accountCreated;
    
    @Schema(description = "Lead creation stage")
    private Stage leadCreated;
    
    @Schema(description = "Application submission stage")
    private Stage applicationSubmitted;
    
    @Schema(description = "Application approval stage")
    private Stage applicationApproved;
    
    @Schema(description = "Use case declaration stage")
    private Stage useCaseDeclared;
    
    @Schema(description = "Number of users declaration stage")
    private Stage numberOfUsersDeclared;
    
    @Schema(description = "Application drafting stage")
    private Stage applicationDrafted;
    
    @Schema(description = "Privacy policy review stage")
    private Stage privacyPolicyReviewed;
    
    @Schema(description = "Terms of service review stage")
    private Stage termsOfServiceReviewed;
    
    @Schema(description = "Opt-in forms stage")
    private Stage optInForms;
    
    @Schema(description = "Application denial stage")
    private Stage applicationDenied;
    
    @Schema(description = "Application pending website updates stage")
    private Stage applicationPendingWebsiteUpdates;
    
    @Schema(description = "Application resubmission stage")
    private Stage applicationResubmitted;
}
