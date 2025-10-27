package org.truskovski.is1lab.Event.services.validators.impl;

import org.springframework.stereotype.Component;
import org.truskovski.is1lab.Event.services.validators.ValidateInterface;
import org.truskovski.is1lab.exceptions.ValidationException;
import org.truskovski.is1lab.store.entity.LocationEntity;

@Deprecated
@Component
public class LocationValidator implements ValidateInterface<LocationEntity> {

    @Override
    public void validate(LocationEntity entity) throws ValidationException {

    }
}
