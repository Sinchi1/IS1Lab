package org.truskovski.is1lab.Event.services.filecontentservice;

import org.springframework.web.multipart.MultipartFile;

@FunctionalInterface
public interface ImportOperation {
    void execute(MultipartFile file, String minioKey);
}
