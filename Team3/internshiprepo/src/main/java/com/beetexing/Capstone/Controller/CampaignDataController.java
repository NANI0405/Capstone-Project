package com.beetexing.Capstone.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.beetexing.Capstone.Entity.CampaignData;
import com.beetexing.Capstone.Service.CampaignDataService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/")
@Tag(name = "Campaign Data", description = "APIs for managing SMS campaign configurations and metadata")
public class    CampaignDataController {
    @Autowired
    private CampaignDataService api2Service;

    @GetMapping("/getCampaignData")
    @Operation(
        summary = "Get Campaign Configuration",
        description = "Retrieves the complete configuration and metadata for a specific SMS campaign. " +
                    "This includes campaign settings like use case, age-gated content flags, call-to-action messages, " +
                    "privacy policy links, opt-in/opt-out keywords and messages, subscriber help information, " +
                    "and example messages. This data is essential for SMS campaign compliance and proper message flow."
    )
    @ApiResponse(responseCode = "200", description = "Successfully retrieved campaign configuration data",
                content = @Content(schema = @Schema(implementation = Map.class)))
    public Map<String, Object> getCampaignData(
        @Parameter(description = "Unique identifier for the brand/organization", required = true)
        @RequestParam String brandId, 
        @Parameter(description = "Unique identifier for the specific campaign", required = true)
        @RequestParam String campaignId) {
        return api2Service.getCampaignData(brandId, campaignId);
    }

    @PostMapping("/postData/{brandId}/{campaignId}")
    @Operation(
        summary = "Create New Campaign Configuration",
        description = "Creates a new SMS campaign configuration with all required compliance settings. " +
                    "This endpoint stores campaign metadata including use case, content restrictions, " +
                    "message templates, privacy policy information, opt-in/opt-out keywords, " +
                    "subscriber help messages, and example message content. " +
                    "The configuration must comply with SMS marketing regulations and carrier requirements."
    )
    @ApiResponse(responseCode = "201", description = "Campaign configuration created successfully",
                content = @Content(schema = @Schema(implementation = CampaignData.class)))
    public CampaignData postIt(
        @Parameter(description = "Unique identifier for the brand/organization", required = true)
        @PathVariable String brandId, 
        @Parameter(description = "Unique identifier for the specific campaign", required = true)
        @PathVariable String campaignId,
        @Parameter(description = "Complete campaign configuration data including use case, messages, compliance settings, and metadata", required = true)
        @RequestBody Map<String, Object> requestBody) {
        return api2Service.postIt(brandId, campaignId, requestBody);
    }
}
