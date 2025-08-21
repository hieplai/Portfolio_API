package com.example.portfolio_be.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.portfolio_be.dto.request.SkillRequest;
import com.example.portfolio_be.dto.response.SkillResponse;
import com.example.portfolio_be.mapper.SkillMapper;
import com.example.portfolio_be.payload.ApiResponse;
import com.example.portfolio_be.service.ISkillService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/skills")
@Tag(name = "Skill API", description = "Quản lý kỹ năng")
public class SkillController {

    private final ISkillService iSkillService;

    public SkillController(ISkillService iSkillService, SkillMapper mapper) {
        this.iSkillService = iSkillService;
    }

    @Operation(summary = "Lấy danh sách kỹ năng (phân trang)")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<SkillResponse>>> fetchAllSkill(Pageable pageable) {
        Page<SkillResponse> page = iSkillService.fetchAllSkill(pageable);
        return ResponseEntity.ok(ApiResponse.success(page));
    }

    @Operation(summary = "Lấy chi tiết kỹ năng theo ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SkillResponse>> fetchSkillById(@PathVariable Long id) {
        SkillResponse response = iSkillService.fetchSkillById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Tạo mới kỹ năng")
    @PostMapping
    public ResponseEntity<ApiResponse<SkillResponse>> createSkill(@RequestBody @Valid SkillRequest request) {
        SkillResponse response = iSkillService.createSkill(request);
        return ResponseEntity.ok(ApiResponse.create(response));
    }

    @Operation(summary = "Cập nhật kỹ năng")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SkillResponse>> updateSkill(@PathVariable Long id,
            @RequestBody @Valid SkillRequest request) {
        SkillResponse response = iSkillService.updateSkill(id, request);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Xoá kỹ năng theo ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSkill(@PathVariable Long id) {
        iSkillService.deleteSkillById(id);
        return ResponseEntity.noContent().build();
    }

}
