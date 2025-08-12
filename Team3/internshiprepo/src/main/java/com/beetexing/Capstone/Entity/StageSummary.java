package com.beetexing.Capstone.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(description = "Summary information for a specific stage")
public class StageSummary {
    @Schema(description = "Name of the stage", example = "leadCreated")
    private String stage;
    
    @Schema(description = "Count of records in this stage", example = "150")
    private int count;
    
    @Schema(description = "Percentage of total records in this stage", example = "25.5")
    private double percentage;
}
