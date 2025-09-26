package org.truskovski.is1lab.services.serviceinterfaces;

import java.util.List;

public interface RepositoryServiceInterface<T, ID> {
    void save(T entity);
    T findById(ID id);
    List<T> findAll();
    void deleteById(ID id);
    void deleteAll();

}
