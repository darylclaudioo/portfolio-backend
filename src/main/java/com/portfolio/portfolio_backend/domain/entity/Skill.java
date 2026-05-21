package com.portfolio.portfolio_backend.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "skills")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Skill {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "icon_url", length = 500)
    private String iconUrl;

    @Column(length = 80)
    private String category;

    @Column(columnDefinition = "INT CHECK (proficiency BETWEEN 1 AND 100)")
    private Integer proficiency;

    @Column(name = "sort_order")
    @Builder.Default
    private Integer sortOrder = 0;
}
