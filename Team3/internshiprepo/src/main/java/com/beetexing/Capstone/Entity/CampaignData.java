package com.beetexing.Capstone.Entity;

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
@Document(collection = "Secondapi")
@Schema(description = "Campaign data information")
public class CampaignData {
    @Id
    @Schema(description = "Unique identifier for the campaign data", example = "507f1f77bcf86cd799439012")
    private String id;

    @Field("brandId")
    @Schema(description = "Brand identifier", example = "brand123")
    private String brandId;

    @Field("Campaign Use Case")
    @Schema(description = "Use case for the campaign", example = "Lead Generation")
    private String campaignUseCase;

    @Field("Age-Gated Content(yes or no question)")
    @Schema(description = "Whether the content is age-gated", example = "yes")
    private String ageGated;

    @Field("Call-to-Action/Message Flow")
    @Schema(description = "Call-to-action or message flow description", example = "Click here to learn more")
    private String callToAction;

    @Field("Campaign Description")
    @Schema(description = "Description of the campaign", example = "SMS campaign for lead generation")
    private String campaignDescription;

    @Field("Direct Lending or Loan Arrangement(yes or no)")
    @Schema(description = "Whether direct lending or loan arrangement is involved", example = "no")
    private String loanArrangement;

    @Field("Embedded Link(yes or no question)")
    @Schema(description = "Whether embedded links are used", example = "yes")
    private String embeddedLink;

    @Field("Embedded Phone Number(yes or no question)")
    @Schema(description = "Whether embedded phone numbers are used", example = "no")
    private String embeddedPhone;

    @Field("Example Message 1")
    @Schema(description = "First example message", example = "Welcome to our service!")
    private String exampleMessage1;

    @Field("Example Message 2")
    @Schema(description = "Second example message", example = "Reply STOP to unsubscribe")
    private String exampleMessage2;

    @Field("Example Message 3")
    @Schema(description = "Third example message", example = "Contact us for support")
    private String exampleMessage3;

    @Field("Number Pooling(yes)")
    @Schema(description = "Whether number pooling is used", example = "yes")
    private String numberPooling;

    @Field("Privacy-Policy Link")
    @Schema(description = "Link to privacy policy", example = "https://example.com/privacy")
    private Object privacyPolicyLink;

    @Field("Subscriber Help Keyword")
    @Schema(description = "Keyword for subscriber help", example = "HELP")
    private String subscriberHelpKeyword;

    @Field("Subscriber Help Message")
    @Schema(description = "Message for subscriber help", example = "Reply HELP for assistance")
    private String subscriberHelpMessage;

    @Field("Subscriber Opt-In Keywords")
    @Schema(description = "Keywords for subscriber opt-in", example = "YES, START")
    private String subscriberOptInKeyword;

    @Field("Subscriber Opt-In Message")
    @Schema(description = "Message for subscriber opt-in", example = "You have successfully opted in")
    private String subscriberOptInMessage;

    @Field("Subscriber Opt-Out Keywords")
    @Schema(description = "Keywords for subscriber opt-out", example = "STOP, QUIT")
    private String subscriberOptOutKeyword;

    @Field("Subscriber Opt-Out Message")
    @Schema(description = "Message for subscriber opt-out", example = "You have been unsubscribed")
    private String subscriberOptOutMessage;

    @Field("Terms & Conditions(yes or no question)")
    @Schema(description = "Whether terms and conditions apply", example = "yes")
    private String termsAndConditions;

    @Field("campaignId")
    @Schema(description = "Campaign identifier", example = "campaign456")
    private String campaignId;
}
