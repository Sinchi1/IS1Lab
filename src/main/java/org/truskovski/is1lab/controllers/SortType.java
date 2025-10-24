package org.truskovski.is1lab.controllers;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;

@Getter
@RequiredArgsConstructor
public enum SortType {

    ID_ASC(Sort.by(Sort.Direction.ASC, "id")),
    ID_DESC(Sort.by(Sort.Direction.DESC, "id")),
    ID_ASC_COORDINATES(Sort.by(Sort.Direction.ASC, "coordinates.id")),
    ID_DESC_COORDINATES(Sort.by(Sort.Direction.DESC, "coordinates.id")),
    ID_ASC_FROM(Sort.by(Sort.Direction.ASC, "from.id")),
    ID_DESC_FROM(Sort.by(Sort.Direction.DESC, "from.id")),
    ID_ASC_TO(Sort.by(Sort.Direction.ASC, "to.id")),
    ID_DESC_TO(Sort.by(Sort.Direction.DESC, "to.id")),
    ID_ASC_RATE(Sort.by(Sort.Direction.ASC, "distance")),
    ID_DESC_RATE(Sort.by(Sort.Direction.DESC, "distance")),
    ID_ASC_DIST(Sort.by(Sort.Direction.ASC, "rating")),
    ID_DESC_DIST(Sort.by(Sort.Direction.DESC, "rating")),
    DATE_ASC(Sort.by(Sort.Direction.ASC, "creationDate")),
    DATE_DESC(Sort.by(Sort.Direction.DESC, "creationDate"));

    private final Sort sortValue;

}
