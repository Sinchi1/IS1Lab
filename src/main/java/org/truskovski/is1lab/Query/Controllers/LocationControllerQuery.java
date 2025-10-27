package org.truskovski.is1lab.Query.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.truskovski.is1lab.Query.Service.impl.LocationServiceQuery;
import org.truskovski.is1lab.store.entity.LocationEntity;

import java.util.List;

@Controller
@RequestMapping("api/location")
@AllArgsConstructor
public class LocationControllerQuery {

    private final LocationServiceQuery locationService;

    @GetMapping
    public ResponseEntity<List<LocationEntity>> getAllLocations(){
        return ResponseEntity.ok(locationService.findAll());
    }

}
