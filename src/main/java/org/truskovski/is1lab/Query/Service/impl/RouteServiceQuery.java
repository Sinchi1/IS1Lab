package org.truskovski.is1lab.Query.Service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.truskovski.is1lab.store.entity.Route;
import org.truskovski.is1lab.store.repository.RouteRepository;
import org.truskovski.is1lab.Query.Service.RepositoryServiceInterface;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RouteServiceQuery implements RepositoryServiceInterface<Route, Long> {

    private final RouteRepository routeRepository;
    
    
    public Route findById(Long id) {
        return routeRepository.findById(id).orElse(null);
    }

    public List<Route> findAll() {
        return routeRepository.findAll();
    }

    public Page<Route> findAll(Pageable pageable) {
        return routeRepository.findAll(pageable);
    }
    

}