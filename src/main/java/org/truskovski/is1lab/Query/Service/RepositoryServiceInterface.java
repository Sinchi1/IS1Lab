package org.truskovski.is1lab.Query.Service;

import java.util.List;

public interface RepositoryServiceInterface<T, ID> {
    T findById(ID id);
    List<T> findAll();


}
