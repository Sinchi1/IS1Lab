package org.truskovski.is1lab.Event.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.truskovski.is1lab.Event.services.filecontentservice.impl.FileContentParser;
import org.truskovski.is1lab.Event.services.impl.RouteServiceEvent;
import org.truskovski.is1lab.Event.services.validators.impl.RouteValidator;
import org.truskovski.is1lab.exceptions.ValidationException;
import org.truskovski.is1lab.store.dto.ApiStatus;
import org.truskovski.is1lab.store.entity.Route;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("api/files")
@RequiredArgsConstructor
public class FileControllerEvent {
    final private RouteServiceEvent routeServiceEvent;
    final private FileContentParser fileContentParser;
    final private RouteValidator routeValidator;

    @PostMapping("/multifile")
    public ResponseEntity<ApiStatus> uploadFile(@RequestParam List<MultipartFile> file) throws IOException {
        if (file == null || file.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(new ApiStatus("File is empty"));
        }
        List<Route> parsed;
        for (MultipartFile multipartFile : file) {
            String fileName = multipartFile.getOriginalFilename();
            if (Objects.isNull(fileName)) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(new ApiStatus("unrecognized file name"));
            }
            if (fileName.endsWith(".yml") || fileName.endsWith(".yaml")) {
                parsed = fileContentParser.parseYamlToRouteDTO(multipartFile, Route.class);
            } else if (fileName.endsWith(".json")) {
                parsed = fileContentParser.parseJsonToRouteDTO(multipartFile, Route.class);
            }
            else{
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(new ApiStatus("Unresolved format"));
            }
            parsed.forEach(route -> {
                try {
                    routeValidator.validate(route);
                } catch (ValidationException e) {
                    throw new RuntimeException(e);
                }
            });
            routeServiceEvent.saveAll(parsed);
        }
        return ResponseEntity.ok().body(new ApiStatus("File(`s) uploaded"));
    }



}
