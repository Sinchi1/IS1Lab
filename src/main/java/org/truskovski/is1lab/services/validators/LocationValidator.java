package org.truskovski.is1lab.services.validators;

import org.springframework.stereotype.Component;
import org.truskovski.is1lab.store.entity.LocationEntity;

@Deprecated
@Component
public class LocationValidator {

    public boolean validateLocation(LocationEntity locationEntity) {
    return true;
    }
}
