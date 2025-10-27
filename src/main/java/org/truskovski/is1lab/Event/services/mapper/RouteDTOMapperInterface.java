package org.truskovski.is1lab.Event.services.mapper;

import org.truskovski.is1lab.store.dto.RouteDTO;
import org.truskovski.is1lab.store.entity.Route;

public interface RouteDTOMapperInterface {
    RouteDTO routeEntityToRouteDTO(Route route);
}
