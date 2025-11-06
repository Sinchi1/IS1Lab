package org.truskovski.is1lab.Query.Service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.truskovski.is1lab.Query.Service.RepositoryServiceInterface;
import org.truskovski.is1lab.store.entity.Coordinates;
import org.truskovski.is1lab.store.repository.CoordinatesRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CoordinatesServiceQuery implements RepositoryServiceInterface<Coordinates, Long > {

    private final CoordinatesRepository repository;
    
    public Coordinates findById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public List<Coordinates> findAll() {
        return (List<Coordinates>) repository.findAll();
    }
    
}
