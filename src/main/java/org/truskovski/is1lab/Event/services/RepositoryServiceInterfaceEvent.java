package org.truskovski.is1lab.Event.services;

import java.util.List;

public interface RepositoryServiceInterfaceEvent<T, ID> {
    T save(T entity);
    void deleteById(ID id);
    void deleteAll();

}
