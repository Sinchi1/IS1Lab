package org.truskovski.is1lab.services;

import org.springframework.stereotype.Service;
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

}
