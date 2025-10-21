package org.truskovski.is1lab.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.truskovski.is1lab.exceptions.ValidationException;
import org.truskovski.is1lab.services.RouteService;
import org.truskovski.is1lab.services.mapper.RouteDTOMapper;
import org.truskovski.is1lab.services.validators.impl.RouteValidator;
import org.truskovski.is1lab.store.dto.RouteDTO;
import org.truskovski.is1lab.store.entity.Route;

import java.time.ZonedDateTime;

@RestController
@RequestMapping("api/routes")
@RequiredArgsConstructor
public class RouteController {

    private final RouteService routeService;

    private final RouteValidator routeValidator;

    private final RouteDTOMapper routeDTOMapper;


    @GetMapping("/{id}")
    public ResponseEntity<?> getRoute(@PathVariable Long id){
        return ResponseEntity.ok(
                routeDTOMapper.routeEntityToRouteDTO(
                        routeService.findById(id)));
    }

    @GetMapping
    public ResponseEntity<?> getAllRoutes(
            @RequestParam("offset") Integer offset,
            @RequestParam("limit") Integer limit){
        return ResponseEntity.ok(routeService.findAll(PageRequest.of(offset,limit)));
    }

    @PostMapping
    public ResponseEntity<Long> addRoute(@RequestBody RouteDTO route) throws ValidationException {
        Long id = routeService.createFromDto(route);
        return ResponseEntity.status(HttpStatus.CREATED).body(id);
    }

// Route - новый
// id - старый
    @PutMapping("/{id}")
    public ResponseEntity<?> updateRoute(@RequestBody RouteDTO route, @PathVariable Long id) throws ValidationException {
        routeService.updateById(id, route);
        return ResponseEntity.ok("updated");
    }

    @DeleteMapping
    public ResponseEntity<?> deleteAllRoutes(){
        routeService.deleteAll();
        return ResponseEntity.ok("All routes have been deleted");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRoute(@PathVariable Long id){
        routeService.deleteById(id);
        return  ResponseEntity.ok("Route "+id+" has been deleted");
    }
}
