package org.truskovski.is1lab.services;

import org.springframework.stereotype.Service;
import org.truskovski.is1lab.store.entity.RouteEntity;
import org.truskovski.is1lab.store.repository.RouteRepository;

import java.util.List;

@Service
public class RouteService {

    private final RouteRepository routeRepository;

    public RouteService(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

    public void deleteById(Long id){
        routeRepository.deleteById(id);
    }

    public RouteEntity save(RouteEntity routeEntity) {
        return routeRepository.save(routeEntity);
    }

    public RouteEntity findById(Long id) {
        return routeRepository.findById(id).orElse(null);
    }

    public List<RouteEntity> findAllRoutes(){
        return (List<RouteEntity>) routeRepository.findAll();
    }
}
