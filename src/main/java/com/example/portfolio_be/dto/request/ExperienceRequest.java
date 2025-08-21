package com.example.portfolio_be.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExperienceRequest {

    @NotBlank(message = "Tên công ty không được để trống")
    private String company;

    @NotBlank(message = "Vị trí làm việc không được để trống")
    private String location;

    @NotBlank(message = "Chức vụ làm việc không được để trống")
    private String position;

    @PastOrPresent(message = "Ngày bắt đầu không được vượt quá ngày hiện tại")
    private LocalDate startDate;

    @PastOrPresent(message = "Ngày kết thúc không được vượt quá ngày hiện tại")
    private LocalDate endDate;

    private String description;

    @AssertTrue(message = "Ngày bắt đầu phải trước hoặc bằng ngày kết thúc")
    public boolean isStartDateBeforeEndDate() {
        if (startDate == null || endDate == null)
            return true;
        return startDate.isBefore(endDate);

    }

}
