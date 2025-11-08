package org.truskovski.is1lab.Event.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.truskovski.is1lab.Event.services.RepositoryServiceInterfaceEvent;
import org.truskovski.is1lab.store.entity.Location;
import org.truskovski.is1lab.store.repository.LocationRepository;

@Service
@RequiredArgsConstructor
public class LocationServiceEvent implements RepositoryServiceInterfaceEvent<Location, Long> {

    private final LocationRepository locationRepository;

    public Location save(Location entity) {
        return locationRepository.save(entity);
    }

    public void deleteById(Long id) {
        locationRepository.deleteById(id);
    }

    public void deleteAll() {
        locationRepository.deleteAll();
    }

}
