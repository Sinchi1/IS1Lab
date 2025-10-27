package org.truskovski.is1lab.Query.Service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.truskovski.is1lab.Query.Service.RepositoryServiceInterface;
import org.truskovski.is1lab.store.entity.CoordinatesEntity;
import org.truskovski.is1lab.store.repository.CoordinatesRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CoordinatesServiceQuery implements RepositoryServiceInterface<CoordinatesEntity, Long > {

    private final CoordinatesRepository repository;
    
    public CoordinatesEntity findById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public List<CoordinatesEntity> findAll() {
        return (List<CoordinatesEntity>) repository.findAll();
    }
    
}
