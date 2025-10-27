package org.truskovski.is1lab.Event.services.validators.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.truskovski.is1lab.Event.services.validators.ValidateInterface;
import org.truskovski.is1lab.exceptions.ValidationException;
import org.truskovski.is1lab.store.entity.Route;

import java.util.ArrayList;
import java.util.List;

@Component
@AllArgsConstructor
public class RouteValidator implements ValidateInterface<Route> {

    private final CoordinatesValidator coordinatesValidator;

    public void validate(Route route) throws ValidationException {
        List<String> errors = new ArrayList<String>();
        if (route.getName().isBlank()) {errors.add("Route name cannot be blank or empty.");}
        if (route.getDistance() < 1) {errors.add("Route distance must be greater than 0.");}
        coordinatesValidator.validate(route.getCoordinates());
        if (route.getRating() < 0) {errors.add("Route rating must be greater than 0.");}

        if (!errors.isEmpty()){
            throw new ValidationException(errors);
        }
    }
}
