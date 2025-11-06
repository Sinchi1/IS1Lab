package org.truskovski.is1lab.store.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.truskovski.is1lab.store.entity.Coordinates;

@Repository
public interface CoordinatesRepository extends CrudRepository<Coordinates,Long>  {
}
