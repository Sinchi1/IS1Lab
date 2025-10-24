package org.truskovski.is1lab.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.expression.spel.ast.OpNE;
import org.springframework.stereotype.Service;
import org.truskovski.is1lab.services.mapper.impl.RouteDTOMapper;
import org.truskovski.is1lab.store.dto.RouteDTO;
import org.truskovski.is1lab.store.entity.Route;
import org.truskovski.is1lab.store.repository.RouteRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SpecialOperationsService {

    private final RouteRepository routeRepository;

    private final RouteDTOMapper mapper;

    public Integer getAmountOfRoutesByRating(float rating) {
        List<Route> route = routeRepository.findRouteByRating(rating);
        return route.size();
    }

    public RouteDTO getRouteWithMaxCoordinates(){
        Page<Route> route = routeRepository.findMaxSumOfCoordinates(PageRequest.of(0,1));
        return route.hasContent() ? mapper.routeEntityToRouteDTO(route.getContent().get(0)) : null;
    }

    public Integer getRouteWithRatingGreaterThan(float rating) {
        List<Route> route = routeRepository.findRouteByRatingGreaterThan(rating);
        return route.size();
    }

    public List<RouteDTO> getRouteFromTo(String fromName, String toName) {
        Sort sort = Sort.by(Sort.Direction.DESC, "distance");
        List<Route> routes = routeRepository.findRouteByFrom_NameAndTo_Name(fromName, toName, sort);
        return routes.stream().map(mapper::routeEntityToRouteDTO).collect(Collectors.toList());
    }

}
