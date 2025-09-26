package org.truskovski.is1lab.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.truskovski.is1lab.exceptions.ValidationException;
import org.truskovski.is1lab.services.RouteService;
import org.truskovski.is1lab.services.mapper.RouteDTOMapper;
import org.truskovski.is1lab.services.validators.RouteValidator;
import org.truskovski.is1lab.store.dto.RouteDTO;
import org.truskovski.is1lab.store.entity.RouteEntity;

import java.time.ZonedDateTime;
import java.util.List;

@RestController
@RequestMapping("api")
public class RouteController {

    @Autowired
    RouteService routeService;

    @Autowired
    RouteValidator routeValidator;

    @Autowired
    RouteDTOMapper routeDTOMapper;

    @GetMapping("/get/{id}")
    public ResponseEntity<RouteDTO> getRoute(@PathVariable Long id){
        return ResponseEntity.ok(
                routeDTOMapper.routeEntityToRouteDTO(
                        routeService.findById(id)));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addRoute(@RequestBody RouteEntity routeEntity) throws ValidationException {
        routeEntity.setCreationDate(ZonedDateTime.now());
        routeValidator.validateRoute(routeEntity);
        routeService.save(routeEntity);
        return ResponseEntity.ok("saved");
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<RouteEntity>> getAllRoutes(){
        return ResponseEntity.ok(routeService.findAll());
    }

    @DeleteMapping("/deleteAll")
    public ResponseEntity<?> deleteAllRoutes(){
        return ResponseEntity.ok("All routes have been deleted");
    }
}
