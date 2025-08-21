package com.example.portfolio_be.service;

import io.minio.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.portfolio_be.controller.exception.FileInvalidException;
import com.example.portfolio_be.controller.exception.MinioException;

import java.io.InputStream;

@Service
@RequiredArgsConstructor
public class MinioService {

    private final MinioClient minioClient;

    @Value("${minio.url}")
    private String minioUrl;

    @Value("${minio.bucket.user}")
    private String userBucket;

    public String getUserBucket() {
        return userBucket;
    }

    public String uploadFile(String bucket, String objectName, MultipartFile file) {
        try {
            createBucketIfNotExists(bucket);

            String contentType = file.getContentType();
            if (contentType == null || !isValidImageType(contentType)) {
                throw new FileInvalidException("Chỉ cho phép các định dạng ảnh: PNG, JPEG, JPG, GIF");
            }

            try (InputStream is = file.getInputStream()) {
                PutObjectArgs args = PutObjectArgs.builder()
                        .bucket(bucket)
                        .object(objectName)
                        .stream(is, file.getSize(), -1)
                        .contentType(contentType)
                        .build();
                minioClient.putObject(args);
            }

            return buildPublicUrl(bucket, objectName);
        } catch (Exception ex) {
            throw new MinioException("Lỗi khi upload file lên MinIO", ex);
        }
    }

    private boolean isValidImageType(String contentType) {
        return contentType.equals("image/png")
                || contentType.equals("image/jpeg")
                || contentType.equals("image/jpg")
                || contentType.equals("image/gif");
    }

    public String buildPublicUrl(String bucket, String objectName) {
        return String.format("%s/%s/%s", minioUrl, bucket, objectName);
    }

    private void createBucketIfNotExists(String bucketName) {
        try {
            boolean exists = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
            if (!exists) {
                minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
            }

            String policy = generateReadOnlyPolicy(bucketName);
            minioClient.setBucketPolicy(
                    SetBucketPolicyArgs.builder()
                            .bucket(bucketName)
                            .config(policy)
                            .build());
        } catch (Exception ex) {
            throw new MinioException("Không thể tạo bucket hoặc set policy", ex);
        }
    }

    private String generateReadOnlyPolicy(String bucketName) {
        return "{\n" +
                "  \"Version\": \"2012-10-17\",\n" +
                "  \"Statement\": [\n" +
                "    {\n" +
                "      \"Effect\": \"Allow\",\n" +
                "      \"Principal\": \"*\",\n" +
                "      \"Action\": [\"s3:GetObject\"],\n" +
                "      \"Resource\": [\"arn:aws:s3:::" + bucketName + "/*\"]\n" +
                "    }\n" +
                "  ]\n" +
                "}";
    }
}
