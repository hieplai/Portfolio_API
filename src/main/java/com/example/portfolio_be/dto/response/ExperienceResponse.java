package com.example.portfolio_be.dto.response;

import java.time.LocalDate;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ExperienceResponse {
    private Long id;
    private String company;
    private String location;
    private String position;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;
}
