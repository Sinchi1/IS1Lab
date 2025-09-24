package org.truskovski.is1lab.services;

import org.springframework.stereotype.Service;
import org.truskovski.is1lab.store.entity.LocationEntity;
import org.truskovski.is1lab.store.repository.LocationRepository;

import java.util.List;

@Service
public class LocationService {

    private final LocationRepository locationRepository;

    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public LocationEntity createLocation(LocationEntity location) {
        return locationRepository.save(location);
    }

    public void deleteLocation(LocationEntity location) {
        locationRepository.delete(location);
    }

    public LocationEntity findById(Long id){
        return locationRepository.findById(id).orElse(null);
    }

    public List<LocationEntity> findAllLocations(){
        return  (List<LocationEntity>) locationRepository.findAll();
    }
}
