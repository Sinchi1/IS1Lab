package org.truskovski.is1lab.services;

import com.sun.istack.NotNull;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.truskovski.is1lab.services.serviceinterfaces.RepositoryServiceInterface;
import org.truskovski.is1lab.store.entity.CoordinatesEntity;
import org.truskovski.is1lab.store.entity.LocationEntity;
import org.truskovski.is1lab.store.entity.Route;
import org.truskovski.is1lab.store.repository.RouteRepository;

import java.time.ZonedDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RouteService implements RepositoryServiceInterface<Route, Long> {

    private final RouteRepository routeRepository;

    public void deleteById(Long id){
        routeRepository.deleteById(id);
    }

    public void deleteAll(){
        routeRepository.deleteAll();
    }

    public void save(Route entity) {
        routeRepository.save(entity);
    }

    public Route findById(Long id) {
        return routeRepository.findById(id).orElse(null);
    }

    public List<Route> findAll() {
        return routeRepository.findAll();
    }

    public List<Route> findAll(Pageable pageable) {
        return routeRepository.findAll(pageable).getContent();
    }

    /*
    * Это ужасно, но оказалось необходимо...
    */
    @Transactional
    public void updateById(Long id, Route newEntity) {
        Route oldEntity = routeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Route " + id));

        routeRepository.save(changeFieldOfRoute(oldEntity, newEntity));
    }

    /*
    * Везде будет такая логика, что мы из существующего id стягиваем
    * его поля и интегрируем их в новую сущность.
    */
    @Transactional
    public void insertInPrevios(Long id, Route entity) {
        LocationEntity to = findById(id).getTo();
        LocationEntity from = findById(id).getFrom();
        // Вот здесь не очень уверен, потому что большая часть полей будет null
        // Может нужен DTO
        CoordinatesEntity coordinatesEntity = findById(id).getCoordinates();
        entity.setFrom(from);
        entity.setTo(to);
        entity.setCoordinates(coordinatesEntity);
        routeRepository.save(entity);
    }

    private Route changeFieldOfRoute(@NotNull Route oldEntity, @NotNull Route newEntity) {
        // --- FROM ---
        if (oldEntity.getFrom() == null && newEntity.getFrom() != null) {
            oldEntity.setFrom(newEntity.getFrom());
        } else if (oldEntity.getFrom() != null && newEntity.getFrom() != null) {
            oldEntity.getFrom().setName(newEntity.getFrom().getName());
            oldEntity.getFrom().setX(newEntity.getFrom().getX());
            oldEntity.getFrom().setY(newEntity.getFrom().getY());
            oldEntity.getFrom().setZ(newEntity.getFrom().getZ());
        }

        // --- TO ---
        if (oldEntity.getTo() == null && newEntity.getTo() != null) {
            oldEntity.setTo(newEntity.getTo());
        } else if (oldEntity.getTo() != null && newEntity.getTo() != null) {
            oldEntity.getTo().setName(newEntity.getTo().getName());
            oldEntity.getTo().setX(newEntity.getTo().getX());
            oldEntity.getTo().setY(newEntity.getTo().getY());
            oldEntity.getTo().setZ(newEntity.getTo().getZ());
        }

        // --- COORDINATES ---
        if (oldEntity.getCoordinates() == null && newEntity.getCoordinates() != null) {
            oldEntity.setCoordinates(newEntity.getCoordinates());
        } else if (oldEntity.getCoordinates() != null && newEntity.getCoordinates() != null) {
            oldEntity.getCoordinates().setX(newEntity.getCoordinates().getX());
            oldEntity.getCoordinates().setY(newEntity.getCoordinates().getY());
        }

        // --- Основные поля ---
        oldEntity.setName(newEntity.getName());
        oldEntity.setRating(newEntity.getRating());
        oldEntity.setDistance(newEntity.getDistance());

        if (newEntity.getCreationDate() != null) {
            oldEntity.setCreationDate(newEntity.getCreationDate());
        }

        return oldEntity;
        // creationDate не трогаем
    }

}