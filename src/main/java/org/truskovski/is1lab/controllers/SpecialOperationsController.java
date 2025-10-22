package org.truskovski.is1lab.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.truskovski.is1lab.services.impl.RouteService;
import org.truskovski.is1lab.services.impl.SpecialOperationsService;
import org.truskovski.is1lab.store.dto.RouteDTO;

@Controller
@RequestMapping("api/special")
@RequiredArgsConstructor
public class SpecialOperationsController {

    private final SpecialOperationsService specialOperationsService;

    @GetMapping("/{number}")
    public ResponseEntity<?> getRoutesByFloat(@PathVariable float number) {
        Integer count = specialOperationsService.getAmountOfRoutesByRating(number);
        return ResponseEntity.status(HttpStatus.FOUND).body(count);
    }

    @GetMapping("/greater/{number}")
    public ResponseEntity<?> getRoutesByFloatGreaterThan(@PathVariable float number) {
        Integer count = specialOperationsService.getRouteWithRatingGreaterThan(number);
        return ResponseEntity.status(HttpStatus.OK).body(count);
    }

    @GetMapping("/max")
    public ResponseEntity<?> getMaxRoute() {
        RouteDTO routeDTO = specialOperationsService.getRouteWithMaxCoordinates();
        return ResponseEntity.status(HttpStatus.FOUND).body(routeDTO.getName());
    }
}
