package org.truskovski.is1lab.Event.services.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.truskovski.is1lab.Event.services.filecontentservice.ImportOperation;

@Service
@RequiredArgsConstructor
@Slf4j
public class DistributedTransactionManager {

    private final MinioEventService minioService;

    public void executeImportTransaction(
            MultipartFile file,
            ImportOperation importOperation
    ) {
        String minioKey = null;
        try {
            log.info("Uploading file to MinIO...");
            minioKey = minioService.uploadFile(file);

            log.info("Executing DB operation...");
            importOperation.execute(file, minioKey);

            log.info("Distributed transaction completed");
        } catch (Exception e) {
            log.error("Distributed transaction failed", e);
            if (minioKey != null) {
                minioService.deleteFile(minioKey);
            }
            throw e;
        }
    }
}

