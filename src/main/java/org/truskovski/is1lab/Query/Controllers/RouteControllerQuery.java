package org.truskovski.is1lab.Query.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.truskovski.is1lab.Event.services.mapper.impl.RouteDTOMapper;
import org.truskovski.is1lab.Query.Service.impl.RouteServiceQuery;
import org.truskovski.is1lab.store.SortType;

@RestController
@RequestMapping("api/routes")
@RequiredArgsConstructor
public class RouteControllerQuery {


    private final RouteServiceQuery routeService;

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
}
