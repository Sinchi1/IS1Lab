package org.truskovski.is1lab.Event.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.truskovski.is1lab.Event.services.RepositoryServiceInterfaceEvent;
import org.truskovski.is1lab.store.entity.Coordinates;
import org.truskovski.is1lab.store.repository.CoordinatesRepository;

@Service
@RequiredArgsConstructor
public class CoordinatesServiceEvent implements RepositoryServiceInterfaceEvent<Coordinates, Long > {

    private final CoordinatesRepository repository;

    public Coordinates save(Coordinates coordinates) {
        return repository.save(coordinates);
    }

    public void deleteAll() {
        repository.deleteAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
