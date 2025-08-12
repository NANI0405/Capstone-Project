package com.beetexing.Capstone.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Stage information with value and timestamp")
public class Stage {
    @Schema(description = "Value associated with the stage", example = "completed")
    private Object value;
    
    @Schema(description = "Timestamp when the stage was updated", example = "2024-01-15T10:30:00Z")
    private String timestamp;
}
