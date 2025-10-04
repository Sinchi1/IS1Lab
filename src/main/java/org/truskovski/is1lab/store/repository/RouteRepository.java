package org.truskovski.is1lab.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.truskovski.is1lab.store.entity.Route;

@Repository
public interface RouteRepository extends JpaRepository<Route, Long> {
}
