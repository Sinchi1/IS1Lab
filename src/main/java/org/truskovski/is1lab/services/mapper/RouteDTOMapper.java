package org.truskovski.is1lab.services.mapper;

import org.springframework.stereotype.Component;
import org.truskovski.is1lab.services.serviceinterfaces.RouteDTOMapperInterface;
import org.truskovski.is1lab.store.dto.RouteDTO;
import org.truskovski.is1lab.store.entity.RouteEntity;

@Component
public class RouteDTOMapper implements RouteDTOMapperInterface {

    public RouteDTO routeEntityToRouteDTO(RouteEntity routeEntity) {
        RouteDTO routeDTO = new RouteDTO();
        RouteDTO.LocationDTO locationDTOFrom = routeDTO.new LocationDTO();
        RouteDTO.LocationDTO locationDTOTo = routeDTO.new LocationDTO();
        RouteDTO.CoordinatesDTO coordinatesDTO = routeDTO.new CoordinatesDTO();

        locationDTOFrom.setId(routeEntity.getId());
        locationDTOFrom.setName(routeEntity.getFrom().getName());
        locationDTOFrom.setX(routeEntity.getFrom().getX());
        locationDTOFrom.setY(routeEntity.getFrom().getY());
        locationDTOFrom.setZ(routeEntity.getFrom().getZ());

        locationDTOTo.setId(routeEntity.getTo().getId());
        locationDTOTo.setName(routeEntity.getTo().getName());
        locationDTOTo.setX(routeEntity.getTo().getX());
        locationDTOTo.setY(routeEntity.getTo().getY());
        locationDTOTo.setZ(routeEntity.getTo().getZ());

        coordinatesDTO.setId(routeEntity.getCoordinates().getId());
        coordinatesDTO.setX(routeEntity.getCoordinates().getX());
        coordinatesDTO.setY(routeEntity.getCoordinates().getY());

        routeDTO.setId(routeEntity.getId());
        routeDTO.setName(routeEntity.getName());
        routeDTO.setTo(locationDTOTo);
        routeDTO.setFrom(locationDTOFrom);
        routeDTO.setCoordinates(coordinatesDTO);
        routeDTO.setCreationDate(routeEntity.getCreationDate());
        routeDTO.setRating(routeEntity.getRating());
        routeDTO.setDistance(routeEntity.getDistance());

        return routeDTO;
    }
}
