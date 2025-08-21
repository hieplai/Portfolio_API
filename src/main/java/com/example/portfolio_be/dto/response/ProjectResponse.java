package com.example.portfolio_be.dto.response;

import java.time.LocalDate;
import java.util.List;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ProjectResponse {
    private Long id;
    private String title;
    private String description;
    private LocalDate date;
    private String thumbnailUrl;
    private List<String> tags;
}
