package org.truskovski.is1lab.services;

import com.sun.istack.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.truskovski.is1lab.exceptions.ValidationException;
import org.truskovski.is1lab.services.serviceinterfaces.RepositoryServiceInterface;
import org.truskovski.is1lab.services.validators.impl.RouteValidator;
import org.truskovski.is1lab.store.dto.RouteDTO;
import org.truskovski.is1lab.store.entity.CoordinatesEntity;
import org.truskovski.is1lab.store.entity.LocationEntity;
import org.truskovski.is1lab.store.entity.Route;
import org.truskovski.is1lab.store.repository.CoordinatesRepository;
import org.truskovski.is1lab.store.repository.LocationRepository;
import org.truskovski.is1lab.store.repository.RouteRepository;

import java.time.ZonedDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RouteService implements RepositoryServiceInterface<Route, Long> {

    private final RouteRepository routeRepository;

    private final CoordinatesRepository coordinatesRepository;

    private final LocationRepository locationRepository;

    public void deleteById(Long id){
        routeRepository.deleteById(id);
    }

    public void deleteAll(){
        routeRepository.deleteAll();
    }

    public void save(Route entity){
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
    public void updateById(Long id, RouteDTO dto) {
        Route old = routeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Route not found: " + id));
        applyDtoToRouteForUpdate(old, dto);

        routeRepository.save(old);
    }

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
                CoordinatesEntity coordinates = coordinatesRepository.findById(coordsDto.getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Coordinates not found: " + coordsDto.getId()));
                route.setCoordinates(coordinates);
            } else {
                if (route.getCoordinates() == null) {
                    if (coordsDto.getX() == null || coordsDto.getY() == null) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "coordinates are required to create coordinates");
                    }
                    CoordinatesEntity newCoordinates = new CoordinatesEntity();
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
                LocationEntity loc = locationRepository.findById(fromDto.getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "From location not found: " + fromDto.getId()));
                route.setFrom(loc);
            } else {
                if (route.getFrom() == null) {
                    if (fromDto.getX() == null || fromDto.getZ() == null || fromDto.getName() == null) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fields are required to create 'from' location");
                    }
                    LocationEntity From = new LocationEntity();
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
                LocationEntity loc = locationRepository.findById(toDto.getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "To location not found: " + toDto.getId()));
                route.setTo(loc);
            } else {
                if (route.getTo() == null) {
                    if (toDto.getX() == null || toDto.getZ() == null || toDto.getName() == null) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fields are required to create 'to' location");
                    }
                    LocationEntity To = new LocationEntity();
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

    /*
    * Везде будет такая логика, что мы из существующего id стягиваем
    * его поля и интегрируем их в новую сущность.
    */

    private Route changeFieldOfRoute(@NotNull Route oldEntity, @NotNull Route newEntity) {
        if (oldEntity.getFrom() == null && newEntity.getFrom() != null) {
            oldEntity.setFrom(newEntity.getFrom());
        } else if (oldEntity.getFrom() != null && newEntity.getFrom() != null) {
            oldEntity.getFrom().setName(newEntity.getFrom().getName());
            oldEntity.getFrom().setX(newEntity.getFrom().getX());
            oldEntity.getFrom().setY(newEntity.getFrom().getY());
            oldEntity.getFrom().setZ(newEntity.getFrom().getZ());
        }

        if (oldEntity.getTo() == null && newEntity.getTo() != null) {
            oldEntity.setTo(newEntity.getTo());
        } else if (oldEntity.getTo() != null && newEntity.getTo() != null) {
            oldEntity.getTo().setName(newEntity.getTo().getName());
            oldEntity.getTo().setX(newEntity.getTo().getX());
            oldEntity.getTo().setY(newEntity.getTo().getY());
            oldEntity.getTo().setZ(newEntity.getTo().getZ());
        }

        if (oldEntity.getCoordinates() == null && newEntity.getCoordinates() != null) {
            oldEntity.setCoordinates(newEntity.getCoordinates());
        } else if (oldEntity.getCoordinates() != null && newEntity.getCoordinates() != null) {
            oldEntity.getCoordinates().setX(newEntity.getCoordinates().getX());
            oldEntity.getCoordinates().setY(newEntity.getCoordinates().getY());
        }

        oldEntity.setName(newEntity.getName());
        oldEntity.setRating(newEntity.getRating());
        oldEntity.setDistance(newEntity.getDistance());

        if (newEntity.getCreationDate() != null) {
            oldEntity.setCreationDate(newEntity.getCreationDate());
        }


        return oldEntity;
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
                CoordinatesEntity existing = coordinatesRepository.findById(c.getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Coordinates not found: " + c.getId()));
                route.setCoordinates(existing);
            } else {
                if (c.getX() == null || c.getY() == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Coordinates are required");
                }
                CoordinatesEntity newC = new CoordinatesEntity();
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
                LocationEntity existingFrom = locationRepository.findById(f.getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "From location not found: " + f.getId()));
                route.setFrom(existingFrom);
            } else {
                // создать новый from
                if (f.getX() == null || f.getZ() == null || f.getName() == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fields are required for new 'from' location");
                }
                LocationEntity newFrom = new LocationEntity();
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
            LocationEntity existingTo = locationRepository.findById(t.getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "To location not found: " + t.getId()));
            route.setTo(existingTo);
        } else {
            // проверяем обязательные поля для создания новой локации
            if (t.getX() == null || t.getZ() == null || t.getName() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fields are required for new 'to' location");
            }
            LocationEntity newTo = new LocationEntity();
            newTo.setX(t.getX());
            newTo.setY(t.getY());
            newTo.setZ(t.getZ());
            newTo.setName(t.getName());
            locationRepository.save(newTo);
            route.setTo(newTo);
        }

        routeRepository.save(route);

        return route.getId();
    }

}