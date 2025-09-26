package org.truskovski.is1lab.services;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.truskovski.is1lab.services.serviceinterfaces.RepositoryServiceInterface;
import org.truskovski.is1lab.store.dto.RouteDTO;
import org.truskovski.is1lab.store.entity.RouteEntity;
import org.truskovski.is1lab.store.repository.RouteRepository;

import java.util.List;

@Service
public class RouteService implements RepositoryServiceInterface<RouteEntity, Long> {

    private final RouteRepository routeRepository;

    public RouteService(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

    public void deleteById(Long id){
        routeRepository.deleteById(id);
    }

    public void deleteAll(){
        routeRepository.deleteAll();
    }

    public void save(RouteEntity entity) {
        routeRepository.save(entity);
    }

    public RouteEntity findById(Long id) {
        return routeRepository.findById(id).orElse(null);
    }

    public List<RouteEntity> findAll() {
        return List.of();
    }


    /*
    * Это ужасно, но оказалось необходимо...
    */
    @Transactional
    public RouteEntity updateById(Long id, RouteEntity newEntity) {
        RouteEntity oldEntity = routeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Route " + id));
        
        oldEntity.getFrom().setName(newEntity.getFrom().getName());
        oldEntity.getFrom().setX(newEntity.getFrom().getX());
        oldEntity.getFrom().setY(newEntity.getFrom().getY());
        oldEntity.getFrom().setZ(newEntity.getFrom().getZ());

        oldEntity.getTo().setName(newEntity.getTo().getName());
        oldEntity.getTo().setX(newEntity.getTo().getX());
        oldEntity.getTo().setY(newEntity.getTo().getY());
        oldEntity.getTo().setZ(newEntity.getTo().getZ());

        oldEntity.getCoordinates().setId(newEntity.getCoordinates().getId());
        oldEntity.getCoordinates().setX(newEntity.getCoordinates().getX());
        oldEntity.getCoordinates().setY(newEntity.getCoordinates().getY());

        oldEntity.setName(newEntity.getName());
        oldEntity.setCreationDate(newEntity.getCreationDate());
        oldEntity.setRating(newEntity.getRating());
        oldEntity.setDistance(newEntity.getDistance());

        routeRepository.save(oldEntity);
        return oldEntity;
    }

}