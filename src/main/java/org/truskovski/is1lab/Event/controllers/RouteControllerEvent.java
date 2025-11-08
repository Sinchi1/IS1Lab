package org.truskovski.is1lab.Event.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.truskovski.is1lab.Event.services.impl.CoordinatesServiceEvent;
import org.truskovski.is1lab.Event.services.impl.LocationServiceEvent;
import org.truskovski.is1lab.exceptions.ValidationException;
import org.truskovski.is1lab.Event.services.impl.RouteServiceEvent;
import org.truskovski.is1lab.Event.services.mapper.impl.RouteDTOMapper;
import org.truskovski.is1lab.store.dto.RouteDTO;

import javax.validation.Valid;

@Slf4j
@RestController
@RequestMapping("api/routes")
@RequiredArgsConstructor
public class RouteControllerEvent {

    private final RouteServiceEvent routeService;
    private final CoordinatesServiceEvent coordinatesServiceEvent;
    private final LocationServiceEvent locationServiceEvent;

    @PostMapping
    public ResponseEntity<Long> addRoute(@RequestBody @Valid RouteDTO route) throws ValidationException {
        Long id = routeService.createFromDto(route);
        return ResponseEntity.ok(id);
    }

// Route - новый
// id - старый
    @PutMapping("/{id}")
    public ResponseEntity<?> updateRoute(@RequestBody @Valid RouteDTO route, @PathVariable Long id) throws ValidationException {
        routeService.updateById(id,route);
        return ResponseEntity.ok("updated");
    }

    @DeleteMapping
    public ResponseEntity<?> deleteAllRoutes(){
        routeService.deleteAll();
        locationServiceEvent.deleteAll();
        coordinatesServiceEvent.deleteAll();
        return ResponseEntity.ok("All routes have been deleted");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRoute(@PathVariable Long id){
        routeService.deleteById(id);
        return  ResponseEntity.ok("Route "+id+" has been deleted");
    }
}
