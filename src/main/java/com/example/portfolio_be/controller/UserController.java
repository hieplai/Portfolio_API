package com.example.portfolio_be.controller;

import com.example.portfolio_be.domain.User;
import com.example.portfolio_be.dto.request.RegisterRequest;
import com.example.portfolio_be.dto.request.UserRequest;
import com.example.portfolio_be.dto.response.HomeResponse;
import com.example.portfolio_be.dto.response.UserResponse;
import com.example.portfolio_be.payload.ApiResponse;
import com.example.portfolio_be.service.MinioService;
import com.example.portfolio_be.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Quản lý Người dùng", description = "Các API thao tác với người dùng (CRUD, avatar, đăng ký, trang chủ...)")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private MinioService minioService;

    private final PasswordEncoder passwordEncoder;

    public UserController(UserService userService, MinioService minioService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.minioService = minioService;
        this.passwordEncoder = passwordEncoder;
    }

    @Operation(summary = "Lấy thông tin người dùng theo ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(userService.getUserById(id)));
    }

    @Operation(summary = "Tạo mới người dùng")
    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@RequestBody @Valid UserRequest request) {
        return ResponseEntity.ok(ApiResponse.create(userService.createUser(request)));
    }

    @Operation(summary = "Cập nhật thông tin người dùng")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable Long id,
            @RequestBody @Valid UserRequest request) {
        return ResponseEntity.ok(ApiResponse.success(userService.updateUser(id, request)));
    }

    @Operation(summary = "Xóa người dùng theo ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Upload ảnh đại diện cho người dùng")
    @PostMapping("/{id}/avatar")
    public ResponseEntity<ApiResponse<String>> uploadAvatar(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {

        String objectName = "avatar_" + id + "_" + file.getOriginalFilename();
        minioService.uploadFile(minioService.getUserBucket(), objectName, file);
        userService.updateAvatar(id, objectName);

        return ResponseEntity.ok(ApiResponse.success(objectName));
    }

    @Operation(summary = "Lấy dữ liệu trang chủ của người dùng")
    @GetMapping("/home/{id}")
    public ResponseEntity<HomeResponse> getHome(@PathVariable Long id) {
        HomeResponse homeResponse = userService.getHomeUserById(id);
        return ResponseEntity.ok().body(homeResponse);
    }

    @Operation(summary = "Đăng ký tài khoản mới")
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<User>> register(@RequestBody RegisterRequest rq) {
        userService.existsByEmail(rq.getEmail());
        if (!rq.getPassword().equals(rq.getConfirmPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password và Confirm Password không trùng khớp");
        }
        String hashPass = rq.getPassword();
        rq.setPassword(passwordEncoder.encode(hashPass));
        User user = userService.register(rq);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(user));
    }
}
