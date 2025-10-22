package org.truskovski.is1lab.controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.truskovski.is1lab.services.impl.CoordinatesService;
import org.truskovski.is1lab.store.entity.CoordinatesEntity;

import java.util.List;

@Controller
@RequestMapping("api/coordinates")
@AllArgsConstructor
public class CoordinatesController {

    private final CoordinatesService coordinatesService;

    @GetMapping
    public ResponseEntity<List<CoordinatesEntity>> getAllCoordinates(){
        return  ResponseEntity.ok(coordinatesService.findAll());
    }
}
