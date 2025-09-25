package org.truskovski.is1lab.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.truskovski.is1lab.services.RouteService;
import org.truskovski.is1lab.store.entity.RouteEntity;

import java.time.ZonedDateTime;

@RestController
@RequestMapping("api")
public class RouteController {

    @Autowired
    RouteService routeService;

    @GetMapping("/get/{id}")
    public ResponseEntity<RouteEntity> getRoute(@PathVariable Long id){
        return ResponseEntity.ok(routeService.findById(id));
    }

    @PostMapping("/add")
    public ResponseEntity<RouteEntity> addRoute(@RequestBody RouteEntity routeEntity){
        routeEntity.setCreationDate(ZonedDateTime.now());
        if (routeEntity.getDistance() <= 1) {
            return ResponseEntity.badRequest().build();
        }
        if (routeEntity.getRating() <= 0) {
            return ResponseEntity.badRequest().build();
        }

        RouteEntity saved = routeService.save(routeEntity);
        return ResponseEntity.ok(saved);
    }
}
