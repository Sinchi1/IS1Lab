package org.truskovski.is1lab.store.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.truskovski.is1lab.store.entity.RouteEntity;

@Repository
public interface RouteRepository extends CrudRepository<RouteEntity,Long> {
}
