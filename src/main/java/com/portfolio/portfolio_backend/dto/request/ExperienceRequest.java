package com.portfolio.portfolio_backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ExperienceRequest {
    @NotBlank 
    private String company;
    
    @NotBlank 
    private String role;

    
    private String description;
    
    private String location;
    
    @NotNull 
    private LocalDate startDate;
    
    private LocalDate endDate;
    
    private String companyUrl;
    
    private String logoUrl;
    
    private Integer sortOrder;
}