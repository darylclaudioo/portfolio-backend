package com.portfolio.portfolio_backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.portfolio.portfolio_backend.domain.entity.Project;
import com.portfolio.portfolio_backend.domain.entity.ProjectImage;
import com.portfolio.portfolio_backend.dto.request.ProjectRequest;
import com.portfolio.portfolio_backend.dto.response.PageResponse;
import com.portfolio.portfolio_backend.exception.ResourceNotFoundException;
import com.portfolio.portfolio_backend.repository.ProjectRepository;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public PageResponse<Project> getPublishedProjects(
            String category, String search, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        String cat = (category == null || category.isBlank()) ? null : category;
        String srch = (search == null || search.isBlank()) ? null : search;
        Page<Project> result = projectRepository.findPublished(cat, srch, pageable);
        return PageResponse.of(result);
    }

    public Project getBySlug(String slug) {
        return projectRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found: " + slug));
    }

    public List<Project> getAll() {
        return projectRepository.findAll(Sort.by("sortOrder").ascending());
    }

    @Transactional
    public Project create(ProjectRequest request) {
        Project project = buildProject(new Project(), request);
        project.setSlug(generateSlug(request.getTitle()));
        return projectRepository.save(project);
    }

    @Transactional
    public Project update(Long id, ProjectRequest request) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found: " + id));
        buildProject(project, request);
        return projectRepository.save(project);
    }

    @Transactional
    public void delete(Long id) {
        if (!projectRepository.existsById(id))
            throw new ResourceNotFoundException("Project not found: " + id);
        projectRepository.deleteById(id);
    }

    @Transactional
    public Project toggleFeatured(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found: " + id));
        project.setFeatured(!project.getFeatured());
        return projectRepository.save(project);
    }

    // ── helpers ───────────────────────────────────────────────────────────────

    private Project buildProject(Project project, ProjectRequest req) {
        project.setTitle(req.getTitle());
        project.setSummary(req.getSummary());
        project.setDescription(req.getDescription());
        project.setThumbnailUrl(req.getThumbnailUrl());
        project.setDemoUrl(req.getDemoUrl());
        project.setGithubUrl(req.getGithubUrl());
        project.setCategory(req.getCategory());
        project.setStatus(req.getStatus() != null ? req.getStatus() : "PUBLISHED");
        project.setFeatured(req.getFeatured() != null ? req.getFeatured() : false);
        project.setSortOrder(req.getSortOrder() != null ? req.getSortOrder() : 0);

        if (req.getTags() != null)
            project.setTags(req.getTags().toArray(new String[0]));

        if (req.getImages() != null) {
            project.getImages().clear();
            List<ProjectImage> images = new ArrayList<>();
            for (var imgReq : req.getImages()) {
                images.add(ProjectImage.builder()
                        .project(project)
                        .url(imgReq.getUrl())
                        .altText(imgReq.getAltText())
                        .sortOrder(imgReq.getSortOrder() != null ? imgReq.getSortOrder() : 0)
                        .build());
            }
            project.getImages().addAll(images);
        }
        return project;
    }

    private String generateSlug(String title) {
        String normalized = Normalizer.normalize(title, Normalizer.Form.NFD);
        String slug = Pattern.compile("[^\\p{ASCII}]").matcher(normalized).replaceAll("")
                .toLowerCase().trim()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("[\\s-]+", "-");
        // Ensure unique
        String base = slug;
        int counter = 1;
        while (projectRepository.findBySlug(slug).isPresent()) {
            slug = base + "-" + counter++;
        }
        return slug;
    }
}