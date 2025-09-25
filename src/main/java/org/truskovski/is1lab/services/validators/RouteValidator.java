package org.truskovski.is1lab.services.validators;

import org.springframework.stereotype.Component;
import org.truskovski.is1lab.exceptions.ValidationException;
import org.truskovski.is1lab.store.entity.RouteEntity;

import java.util.ArrayList;
import java.util.List;

@Component
public class RouteValidator {

    private final CoordinatesValidator coordinatesValidator;

    public RouteValidator(CoordinatesValidator coordinatesValidator) {
        this.coordinatesValidator = coordinatesValidator;
    }

    public void validateRoute(RouteEntity routeEntity) throws ValidationException {
        List<String> errors = new ArrayList<String>();
        if (routeEntity.getName().isBlank()) {errors.add("Route name cannot be blank or empty.");}
        if (routeEntity.getDistance() < 1) {errors.add("Route distance must be greater than 0.");}
        coordinatesValidator.validateCoordinates(routeEntity.getCoordinates());
        if (routeEntity.getRating() < 0) {errors.add("Route rating must be greater than 0.");}

        if (!errors.isEmpty()){
            throw new ValidationException(errors);
        }
    }
}
