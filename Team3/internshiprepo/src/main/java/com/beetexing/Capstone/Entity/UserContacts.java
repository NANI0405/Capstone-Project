package com.beetexing.Capstone.Entity;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "Firstapi")
@Schema(description = "User contact information")
public class UserContacts {
    @Id
    @Schema(description = "Unique identifier for the contact", example = "507f1f77bcf86cd799439011")
    private String id;

    @Field("contact_user_id")
    @Schema(description = "Contact user identifier", example = "user123")
    private String contactUserId;

    @Field("firstName")
    @Schema(description = "First name of the contact", example = "John")
    private String firstname;

    @Field("lastName")
    @Schema(description = "Last name of the contact", example = "Doe")
    private String lastname;

    @Field("personalPhone")
    @Schema(description = "Personal phone number", example = "+1234567890")
    private String personalPhone;

    @Field("website")
    @Schema(description = "Website URL", example = "https://example.com")
    private String website;

    @Field("timestamp")
    @Schema(description = "Timestamp when the contact was created", example = "2024-01-15T10:30:00Z")
    private Date timestamp;

    @Field("consentGiven")
    @Schema(description = "Whether consent has been given", example = "true")
    private boolean consentGiven;

    @Field("cspId")
    @Schema(description = "CSP (Customer Service Provider) identifier", example = "csp456")
    private String cspId;

    @Field("status")
    @Schema(description = "Current status of the contact")
    private Status status;

    @Field("brandId")
    @Schema(description = "Brand identifier", example = "brand789")
    private String brandId;

    @Field("campaignAppId")
    @Schema(description = "Campaign application identifier", example = "campaign123")
    private String campaignAppId;

    @Field("summary")
    @Schema(description = "Summary of the contact", example = "High-value prospect")
    private String summary;

    @Field("email")
    @Schema(description = "Email address", example = "john.doe@example.com")
    private String email;

    @Field("tcr_assignee_name")
    @Schema(description = "TCR assignee name", example = "Jane Smith")
    private String tcrAssigneeName;
}
