package org.truskovski.is1lab.Query.Service.impl;

import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
@RequiredArgsConstructor
@Slf4j
public class MinioQueryService {

    private final MinioClient minioClient;

    @Value("${minio.bucket-name:import-files}")
    private String bucketName;

    public InputStream downloadFile(String key) {
        try {
            return minioClient.getObject(
                    GetObjectArgs.builder()
                            .bucket(bucketName)
                            .object(key)
                            .build());
        } catch (Exception e) {
            log.error("Error downloading file from MinIO with key: {}", key, e);
            throw new RuntimeException("Error downloading file", e);
        }
    }
}
