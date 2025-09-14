package org.truskovski.is1lab.store.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.truskovski.is1lab.store.entity.LocationEntity;

@Repository
public interface LocationRepository extends CrudRepository<LocationEntity,Long> {
}
