package org.truskovski.is1lab.Query.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.truskovski.is1lab.Query.Service.impl.SpecialOperationsServiceQuery;
import org.truskovski.is1lab.store.dto.RouteDTO;

import java.util.List;

@Controller
@RequestMapping("api/special")
@RequiredArgsConstructor
public class SpecialOperationsControllerQuery {

    private final SpecialOperationsServiceQuery specialOperationsService;

    @GetMapping("/{number}")
    public ResponseEntity<?> getRoutesByFloat(@PathVariable float number) {
        Integer count = specialOperationsService.getAmountOfRoutesByRating(number);
        return ResponseEntity.status(HttpStatus.OK).body(count);
    }

    @GetMapping("/minRating/{number}")
    public ResponseEntity<?> getRoutesByFloatGreaterThan(@PathVariable float number) {
        Integer count = specialOperationsService.getRouteWithRatingGreaterThan(number);
        return ResponseEntity.status(HttpStatus.OK).body(count);
    }

    @GetMapping("/max")
    public ResponseEntity<?> getMaxRoute() {
        RouteDTO routeDTO = specialOperationsService.getRouteWithMaxCoordinates();
        return ResponseEntity.status(HttpStatus.OK).body(routeDTO.getName());
    }

    @GetMapping("/FromTo")
    public ResponseEntity<?> getRouteFromTo(@RequestParam String fromName,@RequestParam String toName) {
        List<RouteDTO> routeDTOS = specialOperationsService.getRouteFromTo(fromName, toName);
        return ResponseEntity.status(HttpStatus.OK).body(routeDTOS);
    }
}
