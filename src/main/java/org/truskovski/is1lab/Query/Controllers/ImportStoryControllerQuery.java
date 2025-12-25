package org.truskovski.is1lab.Query.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.truskovski.is1lab.Query.Service.impl.ImportStoryServiceQuery;
import org.truskovski.is1lab.Query.Service.impl.MinioQueryService;
import org.truskovski.is1lab.store.entity.ImportStory;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/files")
public class ImportStoryControllerQuery {
    private final MinioQueryService minioQueryService;
    private final ImportStoryServiceQuery importStoryServiceQuery;

    @GetMapping("/story")
    public ResponseEntity<List<ImportStory>> getAllFilesStory() {
        return ResponseEntity.ok(importStoryServiceQuery.findAll());
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<InputStreamResource> downloadFile(@PathVariable Long id) {
        ImportStory story = importStoryServiceQuery.findById(id);
        if (story == null || story.getMinioObjectKey() == null) {
            return ResponseEntity.notFound().build();
        }

        java.io.InputStream inputStream = minioQueryService.downloadFile(story.getMinioObjectKey());
        
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + story.getTitle() + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new InputStreamResource(inputStream));
    }
}
