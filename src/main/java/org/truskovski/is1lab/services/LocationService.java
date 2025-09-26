package org.truskovski.is1lab.services;

import org.springframework.stereotype.Service;
import org.truskovski.is1lab.services.serviceinterfaces.RepositoryServiceInterface;
import org.truskovski.is1lab.store.entity.LocationEntity;
import org.truskovski.is1lab.store.repository.LocationRepository;

import java.util.List;

@Service
public class LocationService implements RepositoryServiceInterface<LocationEntity, Long> {

    private final LocationRepository locationRepository;

    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public void save(LocationEntity entity) {
        locationRepository.save(entity);
    }

    public LocationEntity findById(Long id){
        return locationRepository.findById(id).orElse(null);
    }

    public List<LocationEntity> findAll() {
        return (List<LocationEntity>) locationRepository.findAll();
    }

    public void deleteById(Long id) {
        locationRepository.deleteById(id);
    }

    public void deleteAll() {
        locationRepository.deleteAll();
    }

}
