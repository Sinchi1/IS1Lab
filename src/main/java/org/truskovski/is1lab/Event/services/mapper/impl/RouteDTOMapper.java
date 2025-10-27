package org.truskovski.is1lab.Event.services.mapper.impl;

import org.springframework.stereotype.Component;
import org.truskovski.is1lab.Event.services.mapper.RouteDTOMapperInterface;
import org.truskovski.is1lab.store.dto.RouteDTO;
import org.truskovski.is1lab.store.entity.Route;

@Component
public class RouteDTOMapper implements RouteDTOMapperInterface {

    public RouteDTO routeEntityToRouteDTO(Route route) {
        RouteDTO routeDTO = new RouteDTO();
        RouteDTO.LocationDTO locationDTOFrom = new RouteDTO.LocationDTO();
        RouteDTO.LocationDTO locationDTOTo = new RouteDTO.LocationDTO();
        RouteDTO.CoordinatesDTO coordinatesDTO = new RouteDTO.CoordinatesDTO();

        locationDTOFrom.setId(route.getId());
        locationDTOFrom.setName(route.getFrom().getName());
        locationDTOFrom.setX(route.getFrom().getX());
        locationDTOFrom.setY(route.getFrom().getY());
        locationDTOFrom.setZ(route.getFrom().getZ());

        locationDTOTo.setId(route.getTo().getId());
        locationDTOTo.setName(route.getTo().getName());
        locationDTOTo.setX(route.getTo().getX());
        locationDTOTo.setY(route.getTo().getY());
        locationDTOTo.setZ(route.getTo().getZ());

        coordinatesDTO.setId(route.getCoordinates().getId());
        coordinatesDTO.setX(route.getCoordinates().getX());
        coordinatesDTO.setY(route.getCoordinates().getY());

        routeDTO.setId(route.getId());
        routeDTO.setName(route.getName());
        routeDTO.setTo(locationDTOTo);
        routeDTO.setFrom(locationDTOFrom);
        routeDTO.setCoordinates(coordinatesDTO);
        routeDTO.setCreationDate(route.getCreationDate());
        routeDTO.setRating(route.getRating());
        routeDTO.setDistance(route.getDistance());

        return routeDTO;
    }
}
