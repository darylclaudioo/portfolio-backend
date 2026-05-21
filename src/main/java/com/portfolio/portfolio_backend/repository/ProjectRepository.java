package com.portfolio.portfolio_backend.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.portfolio.portfolio_backend.domain.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    Optional<Project> findBySlug(String slug);

    @Query("""
        SELECT p FROM Project p
        WHERE p.status = 'PUBLISHED'
        AND (:category IS NULL OR p.category = :category)
        AND (:search IS NULL OR LOWER(p.title) LIKE LOWER(CONCAT('%', :search, '%')))
        ORDER BY p.sortOrder ASC, p.createdAt DESC
        """)
    Page<Project> findPublished(@Param("category") String category,
                                @Param("search") String search,
                                Pageable pageable);
}