package com.portfolio.portfolio_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.portfolio.portfolio_backend.domain.entity.Experience;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {
    List<Experience> findAllByOrderBySortOrderAscStartDateDesc();
}