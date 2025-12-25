package org.truskovski.is1lab.Event.services.filecontentservice.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.truskovski.is1lab.Event.services.filecontentservice.FileConverterInterface;
import org.truskovski.is1lab.store.entity.Route;


import java.io.IOException;
import java.util.List;

@Service
public class FileContentParser implements FileConverterInterface<MultipartFile, Route> {

    public FileContentParser(@Qualifier("JsonParser") ObjectMapper mapper, @Qualifier("YamlParser") YAMLMapper yamlMapper) {
        this.mapper = mapper;
        this.yamlMapper = yamlMapper;
    }

    final ObjectMapper mapper;

    final YAMLMapper yamlMapper;

    public List<Route> parseJsonToRouteDTO(MultipartFile file, Class<Route> clazz) throws IOException {
        JsonNode node = mapper.readTree(file.getInputStream());
        if (node.isArray()) {
            return mapper.readerFor(new TypeReference<List<Route>>() {}).readValue(node);
        } else {
            Route route = mapper.readerFor(clazz).readValue(node);
            return java.util.Collections.singletonList(route);
        }
    }

    public List<Route> parseYamlToRouteDTO(MultipartFile file, Class<Route> clazz) throws IOException {
        JsonNode node = yamlMapper.readTree(file.getInputStream());
        if (node.isArray()) {
            return yamlMapper.readerFor(new TypeReference<List<Route>>() {}).readValue(node);
        } else {
            Route route = yamlMapper.readerFor(clazz).readValue(node);
            return java.util.Collections.singletonList(route);
        }
    }

}
