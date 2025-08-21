package com.example.portfolio_be.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class ProjectRequest {

    @NotBlank(message = "Tiêu đề không được để trống")
    private String title;

    @NotBlank(message = "Mô tả không được để trống")
    private String description;

    @NotNull(message = "Ngày không được để trống")
    private LocalDate date;

    @NotEmpty(message = "Tags không được để trống")
    private List<@NotBlank String> tags;

    @NotBlank(message = "Ảnh thumbnail không được để trống")
    private String thumbnailUrl;
}
