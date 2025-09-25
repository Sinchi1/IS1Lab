package org.truskovski.is1lab.services.validators;

import org.springframework.stereotype.Component;
import org.truskovski.is1lab.exceptions.ValidationException;
import org.truskovski.is1lab.store.entity.CoordinatesEntity;

import java.util.ArrayList;
import java.util.List;

@Component
public class CoordinatesValidator {

    public void validateCoordinates(CoordinatesEntity coordinatesEntity) throws ValidationException {
        List<String> errors = new ArrayList<>();
        if (coordinatesEntity.getX() > 755) {errors.add("Route coordinates cannot be greater than 755.");}
        if (coordinatesEntity.getY() > 925){errors.add("Route coordinates cannot be greater than 925.");}

        if (!errors.isEmpty()){
            throw new ValidationException(errors);
        }
    }
}
