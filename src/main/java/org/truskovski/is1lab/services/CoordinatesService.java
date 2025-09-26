package org.truskovski.is1lab.services;

import org.springframework.stereotype.Service;
import org.truskovski.is1lab.services.serviceinterfaces.RepositoryServiceInterface;
import org.truskovski.is1lab.store.dto.RouteDTO;
import org.truskovski.is1lab.store.entity.CoordinatesEntity;
import org.truskovski.is1lab.store.repository.CoordinatesRepository;

import java.util.List;

@Service
public class CoordinatesService implements RepositoryServiceInterface<CoordinatesEntity, Long > {

    private final CoordinatesRepository repository;

    public CoordinatesService(final CoordinatesRepository repository) {
        this.repository = repository;
    }

    public void save(CoordinatesEntity coordinatesEntity) {
        repository.save(coordinatesEntity);
    }

    public void deleteAll() {
        repository.deleteAll();
    }

    public CoordinatesEntity findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<CoordinatesEntity> findAll() {
        return (List<CoordinatesEntity>) repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
