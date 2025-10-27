package org.truskovski.is1lab.Event.services;

import java.util.List;

public interface RepositoryServiceInterfaceEvent<T, ID> {
    void save(T entity);
    void deleteById(ID id);
    void deleteAll();

}
