package com.example.portfolio_be.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.portfolio_be.dto.request.ExperienceRequest;
import com.example.portfolio_be.dto.response.ExperienceResponse;
import com.example.portfolio_be.payload.ApiResponse;
import com.example.portfolio_be.service.ExperienceService;
import org.springframework.data.domain.Sort;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/experiences")
@Tag(name = "Kinh nghiệm làm việc", description = "Các API quản lý thông tin kinh nghiệm làm việc của người dùng")
@SecurityRequirement(name = "bearerAuth")
public class ExperienceController {

    private final ExperienceService experienceService;

    public ExperienceController(ExperienceService experienceService) {
        this.experienceService = experienceService;
    }

    @GetMapping
    @Operation(summary = "Lấy danh sách kinh nghiệm", description = "Trả về danh sách các kinh nghiệm làm việc theo phân trang (pageable)")
    public ResponseEntity<ApiResponse<Page<ExperienceResponse>>> fetchAll(
            @PageableDefault(size = 10, page = 0, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {

        Page<ExperienceResponse> page = experienceService.fetchAllExperience(pageable);
        return ResponseEntity.ok(ApiResponse.success(page));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Xem chi tiết kinh nghiệm", description = "Trả về thông tin chi tiết của một kinh nghiệm làm việc theo ID")
    public ResponseEntity<ApiResponse<ExperienceResponse>> fetchExperinceById(@PathVariable Long id) {
        ExperienceResponse experienceResponse = experienceService.fetchExperienceById(id);
        return ResponseEntity.ok().body(ApiResponse.success(experienceResponse));
    }

    @PostMapping
    @Operation(summary = "Thêm kinh nghiệm mới", description = "Tạo mới một bản ghi kinh nghiệm làm việc")
    public ResponseEntity<ApiResponse<ExperienceResponse>> createExperience(@RequestBody @Valid ExperienceRequest rq) {
        ExperienceResponse experienceResponse = experienceService.createExperience(rq);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.create(experienceResponse));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Cập nhật kinh nghiệm", description = "Cập nhật thông tin của một kinh nghiệm làm việc theo ID")
    public ResponseEntity<ApiResponse<ExperienceResponse>> updateExperience(@RequestBody @Valid ExperienceRequest rq,
            @PathVariable Long id) {
        ExperienceResponse experienceResponse = experienceService.updateExperience(id, rq);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(experienceResponse));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Xoá kinh nghiệm", description = "Xoá một bản ghi kinh nghiệm làm việc theo ID")
    public ResponseEntity<Void> deleteExperince(@PathVariable Long id) {
        experienceService.deleteExperinceById(id);
        return ResponseEntity.noContent().build();
    }
}
