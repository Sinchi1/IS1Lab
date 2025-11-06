package org.truskovski.is1lab.Query.Service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.truskovski.is1lab.Query.Service.RepositoryServiceInterface;
import org.truskovski.is1lab.store.entity.Location;
import org.truskovski.is1lab.store.repository.LocationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationServiceQuery implements RepositoryServiceInterface<Location, Long> {

    private final LocationRepository locationRepository;
    
    public Location findById(Long id){
        return locationRepository.findById(id).orElseThrow();
    }

    public List<Location> findAll() {
        return (List<Location>) locationRepository.findAll();
    }
    
    public void deleteAll() {
        locationRepository.deleteAll();
    }

}
