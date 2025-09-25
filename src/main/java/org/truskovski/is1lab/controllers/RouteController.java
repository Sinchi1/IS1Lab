package org.truskovski.is1lab.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.truskovski.is1lab.exceptions.ValidationException;
import org.truskovski.is1lab.services.RouteService;
import org.truskovski.is1lab.services.validators.RouteValidator;
import org.truskovski.is1lab.store.entity.RouteEntity;

import java.time.ZonedDateTime;

@RestController
@RequestMapping("api")
public class RouteController {

    @Autowired
    RouteService routeService;

    @Autowired
    RouteValidator routeValidator;

    @GetMapping("/get/{id}")
    public ResponseEntity<RouteEntity> getRoute(@PathVariable Long id){
        return ResponseEntity.ok(routeService.findById(id));
    }

    @PostMapping("/add")
    public ResponseEntity<RouteEntity> addRoute(@RequestBody RouteEntity routeEntity) throws ValidationException {
        routeEntity.setCreationDate(ZonedDateTime.now());
        routeValidator.validateRoute(routeEntity);
        RouteEntity saved = routeService.save(routeEntity);
        return ResponseEntity.ok(saved);
    }
}
