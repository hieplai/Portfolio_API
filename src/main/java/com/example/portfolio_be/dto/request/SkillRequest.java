package com.example.portfolio_be.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SkillRequest {

    @NotBlank(message = "Tên kỹ năng không được để trống")
    private String name;

    @NotBlank(message = "Category không được để trống")
    private String category;
}
