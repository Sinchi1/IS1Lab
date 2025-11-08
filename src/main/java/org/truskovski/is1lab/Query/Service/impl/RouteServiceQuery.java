package org.truskovski.is1lab.Query.Service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.truskovski.is1lab.store.entity.Route;
import org.truskovski.is1lab.store.repository.RouteRepository;
import org.truskovski.is1lab.Query.Service.RepositoryServiceInterface;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RouteServiceQuery implements RepositoryServiceInterface<Route, Long> {

    private final RouteRepository routeRepository;
    
    @Transactional(readOnly = true, isolation = Isolation.READ_COMMITTED)
    public Route findById(Long id) {
        return routeRepository.findById(id).orElse(null);
    }

    public List<Route> findAll() {
        return routeRepository.findAll();
    }

    @Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
    public Page<Route> findAll(Pageable pageable) {
        return routeRepository.findAll(pageable);
    }
    

}