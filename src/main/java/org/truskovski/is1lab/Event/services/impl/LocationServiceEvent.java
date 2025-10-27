package org.truskovski.is1lab.Event.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.truskovski.is1lab.Event.services.RepositoryServiceInterfaceEvent;
import org.truskovski.is1lab.store.entity.LocationEntity;
import org.truskovski.is1lab.store.repository.LocationRepository;

@Service
@RequiredArgsConstructor
public class LocationServiceEvent implements RepositoryServiceInterfaceEvent<LocationEntity, Long> {

    private final LocationRepository locationRepository;

    public void save(LocationEntity entity) {
        locationRepository.save(entity);
    }

    public void deleteById(Long id) {
        locationRepository.deleteById(id);
    }

    public void deleteAll() {
        locationRepository.deleteAll();
    }

}
