package org.truskovski.is1lab.services.serviceinterfaces;

import org.truskovski.is1lab.store.dto.RouteDTO;
import org.truskovski.is1lab.store.entity.RouteEntity;

public interface RouteDTOMapperInterface {
    RouteDTO routeEntityToRouteDTO(RouteEntity routeEntity);
}
