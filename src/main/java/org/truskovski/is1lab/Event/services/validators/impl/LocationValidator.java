package org.truskovski.is1lab.Event.services.validators.impl;

import org.springframework.stereotype.Component;
import org.truskovski.is1lab.Event.services.validators.ValidateInterface;
import org.truskovski.is1lab.exceptions.ValidationException;
import org.truskovski.is1lab.store.entity.Location;

@Deprecated
@Component
public class LocationValidator implements ValidateInterface<Location> {

    @Override
    public void validate(Location entity) throws ValidationException {

    }
}
