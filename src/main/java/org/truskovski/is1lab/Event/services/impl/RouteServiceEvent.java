package org.truskovski.is1lab.Event.services.impl;

import jakarta.persistence.OptimisticLockException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.truskovski.is1lab.Event.services.RepositoryServiceInterfaceEvent;
import org.truskovski.is1lab.store.dto.RouteDTO;
import org.truskovski.is1lab.store.entity.Coordinates;
import org.truskovski.is1lab.store.entity.Location;
import org.truskovski.is1lab.store.entity.Route;
import org.truskovski.is1lab.store.repository.CoordinatesRepository;
import org.truskovski.is1lab.store.repository.LocationRepository;
import org.truskovski.is1lab.store.repository.RouteRepository;

import javax.validation.Valid;
import java.time.ZonedDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class RouteServiceEvent implements RepositoryServiceInterfaceEvent<Route, Long> {

    private final RouteRepository routeRepository;

    private final CoordinatesRepository coordinatesRepository;

    private final LocationRepository locationRepository;

    public void deleteById(Long id){
        routeRepository.deleteById(id);
    }

    public void deleteAll(){
        routeRepository.deleteAll();
    }

    public Route save(Route entity){
        return routeRepository.save(entity);
    }

    public Route saveAndFlush(Route entity){
        return routeRepository.saveAndFlush(entity);
    }

    public void saveAll(List<@Valid Route> entities){
        routeRepository.saveAll(entities);
    }

    /*
    * Это ужасно, но оказалось необходимо...
    */
    @Transactional(isolation = Isolation.REPEATABLE_READ)
    public void updateById(Long id, RouteDTO dto) {
        Route old = routeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Route not found: " + id));
        applyDtoToRouteForUpdate(old, dto);

        try {
            routeRepository.save(old);
        } catch (Exception e ) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Route was modified by another user"
            );
        }
    }

    /*
     * Везде будет такая логика, что мы из существующего id стягиваем
     * его поля и интегрируем их в новую сущность.
     */
    private void applyDtoToRouteForUpdate(Route route, RouteDTO dto) {
        if (dto.getName() != null) {
            route.setName(dto.getName());
        }
        route.setDistance(dto.getDistance());
        route.setRating(dto.getRating());

        if (dto.getCreationDate() != null) {
            route.setCreationDate(dto.getCreationDate());
        }

        RouteDTO.CoordinatesDTO coordsDto = dto.getCoordinates();
        if (coordsDto != null) {
            if (coordsDto.getId() != null) {
                Coordinates coordinates = coordinatesRepository.findById(coordsDto.getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Coordinates not found: " + coordsDto.getId()));
                route.setCoordinates(coordinates);
            } else {
                if (route.getCoordinates() == null) {
                    if (coordsDto.getX() == null || coordsDto.getY() == null) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "coordinates are required to create coordinates");
                    }
                    Coordinates newCoordinates = new Coordinates();
                    newCoordinates.setX(coordsDto.getX());
                    newCoordinates.setY(coordsDto.getY());
                    coordinatesRepository.save(newCoordinates);
                    route.setCoordinates(newCoordinates);
                } else {
                    if (coordsDto.getX() != null) route.getCoordinates().setX(coordsDto.getX());
                    if (coordsDto.getY() != null) route.getCoordinates().setY(coordsDto.getY());
                }
            }
        }

        RouteDTO.LocationDTO fromDto = dto.getFrom();
        if (fromDto != null) {
            if (fromDto.getId() != null) {
                Location loc = locationRepository.findById(fromDto.getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "From location not found: " + fromDto.getId()));
                route.setFrom(loc);
            } else {
                if (route.getFrom() == null) {
                    if (fromDto.getX() == null || fromDto.getZ() == null || fromDto.getName() == null) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fields are required to create 'from' location");
                    }
                    Location From = new Location();
                    From.setX(fromDto.getX());
                    From.setY(fromDto.getY());
                    From.setZ(fromDto.getZ());
                    From.setName(fromDto.getName());
                    locationRepository.save(From);
                    route.setFrom(From);
                } else {
                    if (fromDto.getName() != null) route.getFrom().setName(fromDto.getName());
                    if (fromDto.getX() != null) route.getFrom().setX(fromDto.getX());
                    route.getFrom().setY(fromDto.getY());
                    if (fromDto.getZ() != null) route.getFrom().setZ(fromDto.getZ());
                }
            }
        }

        RouteDTO.LocationDTO toDto = dto.getTo();
        if (toDto != null) {
            if (toDto.getId() != null) {
                Location loc = locationRepository.findById(toDto.getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "To location not found: " + toDto.getId()));
                route.setTo(loc);
            } else {
                if (route.getTo() == null) {
                    if (toDto.getX() == null || toDto.getZ() == null || toDto.getName() == null) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fields are required to create 'to' location");
                    }
                    Location To = new Location();
                    To.setX(toDto.getX());
                    To.setY(toDto.getY());
                    To.setZ(toDto.getZ());
                    To.setName(toDto.getName());
                    locationRepository.save(To);
                    route.setTo(To);
                } else {
                    if (toDto.getName() != null) route.getTo().setName(toDto.getName());
                    if (toDto.getX() != null) route.getTo().setX(toDto.getX());
                    route.getTo().setY(toDto.getY());
                    if (toDto.getZ() != null) route.getTo().setZ(toDto.getZ());
                }
            }
        }
    }

    @Transactional
    public Long createFromDto(RouteDTO dto) {
        if (dto.getTo() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "'to' is required");
        }

        Route route = new Route();
        route.setName(dto.getName());
        route.setCreationDate(ZonedDateTime.now());
        route.setDistance(dto.getDistance());
        route.setRating(dto.getRating());

        if (dto.getCoordinates() != null) {
            RouteDTO.CoordinatesDTO c = dto.getCoordinates();
            if (c.getId() != null) {
                Coordinates existing = coordinatesRepository.findById(c.getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Coordinates not found: " + c.getId()));
                route.setCoordinates(existing);
            } else {
                if (c.getX() == null || c.getY() == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Coordinates are required");
                }
                Coordinates newC = new Coordinates();
                newC.setX(c.getX());
                newC.setY(c.getY());
                coordinatesRepository.save(newC);
                route.setCoordinates(newC);
            }
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "coordinates is required");
        }

        if (dto.getFrom() != null) {
            RouteDTO.LocationDTO f = dto.getFrom();
            if (f.getId() != null) {
                Location existingFrom = locationRepository.findById(f.getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "From location not found: " + f.getId()));
                route.setFrom(existingFrom);
            } else {
                // создать новый from
                if (f.getX() == null || f.getZ() == null || f.getName() == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fields are required for new 'from' location");
                }
                Location newFrom = new Location();
                newFrom.setX(f.getX());
                newFrom.setY(f.getY());
                newFrom.setZ(f.getZ());
                newFrom.setName(f.getName());
                locationRepository.save(newFrom);
                route.setFrom(newFrom);
            }
        } else {
            route.setFrom(null);
        }

        RouteDTO.LocationDTO t = dto.getTo();
        if (t.getId() != null) {
            Location existingTo = locationRepository.findById(t.getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "To location not found: " + t.getId()));
            route.setTo(existingTo);
        } else {
            if (t.getX() == null || t.getZ() == null || t.getName() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fields are required for new 'to' location");
            }
            Location newTo = new Location();
            newTo.setX(t.getX());
            newTo.setY(t.getY());
            newTo.setZ(t.getZ());
            newTo.setName(t.getName());
            locationRepository.save(newTo);
            route.setTo(newTo);
        }

        Route savedRoute = routeRepository.saveAndFlush(route);

        log.info("Вернуло объект{}", savedRoute);
        log.info("С полем {}", savedRoute.getId());

        return savedRoute.getId();
    }

}