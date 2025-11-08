package org.truskovski.is1lab.Query.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.truskovski.is1lab.Query.Service.impl.ImportStoryServiceQuery;
import org.truskovski.is1lab.store.entity.ImportStory;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/files")
public class ImportStoryControllerQuery {
    private final ImportStoryServiceQuery importStoryServiceQuery;

    @GetMapping("/story")
    public ResponseEntity<List<ImportStory>> getAllFilesStory() {
        return ResponseEntity.ok(importStoryServiceQuery.findAll());
    }
}
