package org.truskovski.is1lab.store.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.truskovski.is1lab.store.entity.Route;

import java.util.List;
import java.util.Optional;

@Repository
public interface RouteRepository extends JpaRepository<Route, Long> {

    @Query("""
    Select r from Route r 
    order by (r.coordinates.x + r.coordinates.y) DESC 
    """)
    Page<Route> findMaxSumOfCoordinates(Pageable pageable);

    List<Route> findRouteByRating(float rating);

    //•	Вернуть количество объектов, значение поля rating которых больше заданного.
    List<Route> findRouteByRatingGreaterThan(float rating);
}
