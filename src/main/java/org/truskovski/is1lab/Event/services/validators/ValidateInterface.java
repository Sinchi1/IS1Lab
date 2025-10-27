package org.truskovski.is1lab.Event.services.validators;

import org.truskovski.is1lab.exceptions.ValidationException;

public interface ValidateInterface<T> {
     void validate(T entity) throws ValidationException;
}
