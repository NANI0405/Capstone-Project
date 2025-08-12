package com.beetexing.Capstone.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.beetexing.Capstone.Entity.StageSummary;
import com.beetexing.Capstone.Entity.UserContacts;
import com.beetexing.Capstone.Service.UserContactsService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "User Contacts", description = "APIs for managing SMS campaign user contacts, lead tracking, and application progress")
public class UserContactsController {
    @Autowired
    private UserContactsService apiService;

    @GetMapping("/dashboard")
    @Operation(
        summary = "Get Dashboard Analytics",
        description = "Retrieves key performance metrics and counts for the SMS campaign dashboard. " +
                    "This endpoint provides aggregated data including total leads, active campaigns, " +
                    "conversion rates, and other business metrics needed for campaign monitoring and reporting. " +
                    "The data is used to populate dashboard widgets and charts for campaign managers."
    )
    @ApiResponse(responseCode = "200", description = "Successfully retrieved dashboard analytics data",
                content = @Content(schema = @Schema(implementation = Map.class)))
    public Map<String, Integer> getApiCounts() {
        return apiService.getAllApis();
    }

    @GetMapping("/tcr-stages")
    @Operation(
        summary = "Get TCR Stage Analytics",
        description = "Retrieves detailed analytics for Total Cost of Revenue (TCR) stages across all campaigns. " +
                    "This endpoint provides stage-by-stage breakdown showing how many leads are in each stage " +
                    "(account creation, lead creation, application submission, approval, etc.) and their percentages. " +
                    "This data helps track lead progression through the sales funnel and identify bottlenecks."
    )
    @ApiResponse(responseCode = "200", description = "Successfully retrieved TCR stage analytics",
                content = @Content(schema = @Schema(implementation = StageSummary.class)))
    public List<StageSummary> tcrStages() {
        return apiService.getTcrStages();
    }

    @GetMapping("/records")
    @Operation(
        summary = "Get Paginated User Contacts",
        description = "Retrieves a paginated list of user contacts/leads from SMS campaigns. " +
                    "This endpoint returns detailed contact information including personal details, " +
                    "contact preferences, consent status, campaign association, and current application stage. " +
                    "The data is paginated to handle large datasets efficiently. " +
                    "Each record includes the complete lead profile and their progress through the application process."
    )
    @ApiResponse(responseCode = "200", description = "Successfully retrieved paginated user contact records",
                content = @Content(schema = @Schema(implementation = UserContacts.class)))
    public List<UserContacts> getRecords(
        /*@RequestParam(required = false) String status,
        @RequestParam(required = false) String value,
        @RequestParam(required = false) String search,
        @RequestParam(required = false) String date_from,
        @RequestParam(required = false) String date_to,
        @RequestParam(required = false) String tcr_stage,
        @RequestParam(required = false) String min_licenses,
        @RequestParam(required = false) String max_licenses,*/
        @Parameter(description = "Page number for pagination (1-based indexing)", required = true)
        @RequestParam(required = true) int page,
        @Parameter(description = "Number of records to return per page (max 100)", required = true)
        @RequestParam(required = true) int per_page)
    {
        return apiService.getRecords(page, per_page);
    }

    @GetMapping("/details")
    @Operation(
        summary = "Get Specific User Contact Details",
        description = "Retrieves detailed information for a specific user contact/lead by their unique ID. " +
                    "This endpoint returns the complete profile including personal information, contact details, " +
                    "consent status, campaign association, current application stage, and all historical data. " +
                    "Used for detailed lead analysis and individual contact management."
    )
    @ApiResponse(responseCode = "200", description = "Successfully retrieved user contact details",
                content = @Content(schema = @Schema(implementation = UserContacts.class)))
    public UserContacts getRecordById(
        @Parameter(description = "Unique identifier of the user contact record", required = true)
        @RequestParam String id)
    {
        return apiService.getRecordById(id);
    }

    @PutMapping("/records/{recordId}/update")
    @Operation(
        summary = "Update User Contact Record",
        description = "Updates an existing user contact record with new information or status changes. " +
                    "This endpoint allows updating contact details, application progress, consent status, " +
                    "stage progression, and other lead information. " +
                    "Common use cases include updating application status, adding notes, or correcting contact information. " +
                    "The update maintains data integrity and tracks all changes for audit purposes."
    )
    @ApiResponse(responseCode = "200", description = "User contact record updated successfully",
                content = @Content(schema = @Schema(implementation = Map.class)))
    public Map<String, Object> updateRecord(
        @Parameter(description = "Unique identifier of the user contact record to update", required = true)
        @PathVariable String recordId, 
        @Parameter(description = "Updated user contact data including any fields to be modified", required = true)
        @RequestBody Map<String, Object> updatedRecord) {
        return apiService.updateRecord(recordId, updatedRecord);
    }
}
