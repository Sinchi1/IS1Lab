package org.truskovski.is1lab.Event.services.filecontentservice;

import java.io.IOException;
import java.util.List;

public interface FileConverterInterface<T, CLASS_TYPE> {

    List<CLASS_TYPE> parseJsonToRouteDTO(T file, Class<CLASS_TYPE> classType) throws IOException;

    List<CLASS_TYPE> parseYamlToRouteDTO(T file, Class<CLASS_TYPE> classType) throws IOException;
}
