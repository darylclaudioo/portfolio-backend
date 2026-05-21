package com.portfolio.portfolio_backend.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.portfolio.portfolio_backend.dto.response.ApiResponse;
import com.portfolio.portfolio_backend.service.FileStorageService;

import java.net.MalformedURLException;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "Files")
public class FileController {

    private final FileStorageService fileStorageService;

    @PostMapping("/api/admin/upload")
    public ResponseEntity<ApiResponse<Map<String, String>>> upload(
            @RequestParam("file") MultipartFile file) {
        String filename = fileStorageService.store(file);
        String url = "/api/files/" + filename;
        return ResponseEntity.ok(ApiResponse.ok(Map.of("url", url, "filename", filename)));
    }

    @GetMapping("/api/files/{filename:.+}")
    public ResponseEntity<Resource> serve(@PathVariable String filename) {
        try {
            var path = fileStorageService.load(filename);
            Resource resource = new UrlResource(path.toUri());
            if (!resource.exists()) return ResponseEntity.notFound().build();
            String contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=\"" + filename + "\"")
                    .body(resource);
        } catch (MalformedURLException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
