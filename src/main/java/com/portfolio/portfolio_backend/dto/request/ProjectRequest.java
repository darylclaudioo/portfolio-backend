package com.portfolio.portfolio_backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.List;

@Data
public class ProjectRequest {
    @NotBlank 
    @Size(max = 150) 
    private String title;
    
    @Size(max = 500)           
    private String summary;
    
    private String description;
    
    private String thumbnailUrl;
    
    private String demoUrl;
    
    private String githubUrl;
    
    private String category;
    
    private List<String> tags;
    
    private String status;
    
    private Boolean featured;
    
    private Integer sortOrder;
    
    private List<ProjectImageRequest> images;

    @Data
    public static class ProjectImageRequest {
        private String url;
        
        private String altText;
        
        private Integer sortOrder;
    }
}