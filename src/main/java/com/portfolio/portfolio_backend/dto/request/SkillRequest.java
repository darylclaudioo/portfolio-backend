package com.portfolio.portfolio_backend.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SkillRequest {
    @NotBlank 
    private String name;
    
    private String iconUrl;
    
    private String category;
    
    @Min(1) 
    @Max(100)
    private Integer proficiency;
    
    private Integer sortOrder;
}