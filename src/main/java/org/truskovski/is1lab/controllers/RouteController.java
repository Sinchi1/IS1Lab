package org.truskovski.is1lab.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.truskovski.is1lab.exceptions.ValidationException;
import org.truskovski.is1lab.services.impl.RouteService;
import org.truskovski.is1lab.services.mapper.impl.RouteDTOMapper;
import org.truskovski.is1lab.store.dto.RouteDTO;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/routes")
@RequiredArgsConstructor
public class RouteController {

    private final RouteService routeService;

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
            @RequestParam("limit") Integer limit,
            @RequestParam(value = "sort", required = false, defaultValue = "ID_ASC") SortType sort
    ){
        return ResponseEntity.ok(routeService.findAll(PageRequest.of(offset,limit, sort.getSortValue())));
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

    private Sort parseSort(String[] sortParams) {
        if (sortParams == null || sortParams.length == 0) {
            return Sort.unsorted();
        }

        List<Sort.Order> orders = new ArrayList<>();
        for (String s : sortParams) {
            if (s == null || s.trim().isEmpty()) continue;
            String[] parts = s.split(",");
            String property = parts[0].trim();
            Sort.Direction direction = Sort.Direction.ASC;
            if (parts.length > 1 && "desc".equalsIgnoreCase(parts[1].trim())) {
                direction = Sort.Direction.DESC;
            }
            orders.add(new Sort.Order(direction, property));
        }

        return orders.isEmpty() ? Sort.unsorted() : Sort.by(orders);
    }
}
