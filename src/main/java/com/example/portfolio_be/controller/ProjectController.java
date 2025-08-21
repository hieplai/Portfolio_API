package com.example.portfolio_be.controller;

import com.example.portfolio_be.dto.request.ProjectRequest;
import com.example.portfolio_be.dto.response.ProjectResponse;
import com.example.portfolio_be.service.MinioService;
import com.example.portfolio_be.service.ProjectService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
@Tag(name = "Dự án", description = "Các API quản lý thông tin dự án trong portfolio")
@SecurityRequirement(name = "bearerAuth")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private MinioService minioService;

    @GetMapping
    @Operation(summary = "Lấy danh sách dự án", description = "Trả về danh sách toàn bộ các dự án trong hệ thống")
    public ResponseEntity<List<ProjectResponse>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Xem chi tiết dự án", description = "Trả về thông tin chi tiết của một dự án theo ID")
    public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id) {
        return ResponseEntity.ok(projectService.getProjectById(id));
    }

    @PostMapping
    @Operation(summary = "Thêm dự án mới", description = "Tạo một dự án mới với tiêu đề, mô tả, ngày, thumbnail và tags")
    public ResponseEntity<ProjectResponse> createProject(@RequestBody @Valid ProjectRequest request) {
        return ResponseEntity.ok(projectService.createProject(
                request.getTitle(),
                request.getDescription(),
                request.getDate(),
                request.getThumbnailUrl(),
                request.getTags()));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Cập nhật dự án", description = "Cập nhật thông tin dự án theo ID")
    public ResponseEntity<ProjectResponse> updateProject(
            @PathVariable Long id,
            @RequestBody @Valid ProjectRequest request) {
        return ResponseEntity.ok(projectService.updateProject(
                id,
                request.getTitle(),
                request.getDescription(),
                request.getDate(),
                request.getThumbnailUrl(),
                request.getTags()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Xoá dự án", description = "Xoá một dự án theo ID")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/upload-thumbnail")
    @Operation(summary = "Upload ảnh thumbnail cho dự án", description = "Cho phép upload ảnh thumbnail (JPG, PNG, WEBP, tối đa 2MB) lên MinIO và trả về URL")
    public ResponseEntity<String> uploadThumbnail(@RequestPart("file") MultipartFile file) {
        try {
            long maxSize = 2 * 1024 * 1024;
            List<String> allowed = List.of("image/jpeg", "image/png", "image/webp");

            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("File rỗng");
            }

            if (file.getSize() > maxSize) {
                return ResponseEntity.badRequest().body("Ảnh quá lớn, tối đa 2MB");
            }

            if (!allowed.contains(file.getContentType())) {
                return ResponseEntity.badRequest().body("Chỉ chấp nhận JPG, PNG, WEBP");
            }

            String objectName = "projects/project_" + System.currentTimeMillis() + "_" + file.getOriginalFilename();
            String imageUrl = minioService.uploadFile(minioService.getUserBucket(), objectName, file);

            return ResponseEntity.ok(imageUrl);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Lỗi khi upload ảnh: " + e.getMessage());
        }
    }
}
