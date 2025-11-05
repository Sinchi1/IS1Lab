package org.truskovski.is1lab.Event.services.filecontentservice.impl;

import com.fasterxml.jackson.core.type.TypeReference;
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
        return mapper.readValue(file.getInputStream(), new TypeReference<List<Route>>() {});
    }

    public List<Route> parseYamlToRouteDTO(MultipartFile file, Class<Route> clazz) throws IOException {
            return yamlMapper.readValue(file.getInputStream(), new TypeReference<List<Route>>(){});
    }

}
