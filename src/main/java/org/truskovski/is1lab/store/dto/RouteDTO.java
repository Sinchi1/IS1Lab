package org.truskovski.is1lab.store.dto;

import lombok.Data;

@Data
public class RouteDTO {

    private Long id; //Поле не может быть null, Значение поля должно быть больше 0, Значение этого поля должно быть уникальным, Значение этого поля должно генерироваться автоматически
    private String name; //Поле не может быть null, Строка не может быть пустой
    private CoordinatesDTO coordinates; //Поле не может быть null
    private java.time.ZonedDateTime creationDate; //Поле не может быть null, Значение этого поля должно генерироваться автоматически
    private LocationDTO from; //Поле может быть null
    private LocationDTO to; //Поле не может быть null
    private double distance; //Значение поля должно быть больше 1
    private float rating; //Значение поля должно быть больше 0

    @Data
    public static class CoordinatesDTO{
        private Long id;
        private Float x; //Максимальное значение поля: 755, Поле не может быть null
        private Double y; //Максимальное значение поля: 925, Поле не может быть null
    }

    @Data
    public static class LocationDTO {
        private Long id;
        private Long x; //Поле не может быть null
        private long y;
        private Long z; //Поле не может быть null
        private String name; //Поле не может быть null
    }

}
