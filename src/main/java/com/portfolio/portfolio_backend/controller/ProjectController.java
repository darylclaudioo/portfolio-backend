package com.portfolio.portfolio_backend.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.portfolio.portfolio_backend.domain.entity.Project;
import com.portfolio.portfolio_backend.dto.request.ProjectRequest;
import com.portfolio.portfolio_backend.dto.response.ApiResponse;
import com.portfolio.portfolio_backend.dto.response.PageResponse;
import com.portfolio.portfolio_backend.service.ProjectService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name = "Projects")
public class ProjectController {

    private final ProjectService projectService;

    // ── Public ────────────────────────────────────────────────────────────────
    @GetMapping("/api/projects")
    public ResponseEntity<ApiResponse<PageResponse<Project>>> list(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "9") int size) {
        return ResponseEntity.ok(ApiResponse.ok(
                projectService.getPublishedProjects(category, search, page, size)));
    }

    @GetMapping("/api/projects/{slug}")
    public ResponseEntity<ApiResponse<Project>> detail(@PathVariable String slug) {
        return ResponseEntity.ok(ApiResponse.ok(projectService.getBySlug(slug)));
    }

    // ── Admin ─────────────────────────────────────────────────────────────────
    @GetMapping("/api/admin/projects")
    public ResponseEntity<ApiResponse<List<Project>>> adminList() {
        return ResponseEntity.ok(ApiResponse.ok(projectService.getAll()));
    }

    @PostMapping("/api/admin/projects")
    public ResponseEntity<ApiResponse<Project>> create(
            @Valid @RequestBody ProjectRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Project created", projectService.create(request)));
    }

    @PutMapping("/api/admin/projects/{id}")
    public ResponseEntity<ApiResponse<Project>> update(
            @PathVariable Long id, @Valid @RequestBody ProjectRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Project updated", projectService.update(id, request)));
    }

    @DeleteMapping("/api/admin/projects/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        projectService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Project deleted", null));
    }

    @PatchMapping("/api/admin/projects/{id}/toggle-featured")
    public ResponseEntity<ApiResponse<Project>> toggleFeatured(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(projectService.toggleFeatured(id)));
    }
}