package com.example.portfolio_be.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {

    @NotBlank(message = "Họ tên không được để trống")
    private String fullName;

    private String avatarUrl;

    @NotBlank(message = "Mô tả ngắn (bio) không được để trống")
    private String bio;

    @Min(value = 0, message = "Số năm kinh nghiệm phải >= 0")
    private int experienceYears;

    @Min(value = 0, message = "Tổng số dự án phải >= 0")
    private int totalProjects;

    @Email(message = "Email không hợp lệ")
    @NotBlank(message = "Email không được để trống")
    private String email;

    @Pattern(regexp = "^\\d{10,11}$", message = "Số điện thoại phải có 10 đến 11 chữ số")
    private String phoneNumber;

    private String location;
}
