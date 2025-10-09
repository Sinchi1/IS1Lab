package org.truskovski.is1lab.store.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "routeentity")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Route {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id; //Поле не может быть null, Значение поля должно быть больше 0, Значение этого поля должно быть уникальным, Значение этого поля должно генерироваться автоматически

    @Column(name = "name", nullable = false)
    private String name; //Поле не может быть null, Строка не может быть пустой
    
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Coordinates_id", nullable = false)
    private CoordinatesEntity coordinates; //Поле не может быть null

    @Column(name = "creationDate", nullable = false, updatable = false)
    private java.time.ZonedDateTime creationDate; //Поле не может быть null, Значение этого поля должно генерироваться автоматически

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Location_id_from", nullable = false)
    private LocationEntity from; //Поле может быть null

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Location_id_to", nullable = false)
    private LocationEntity to; //Поле не может быть null

    @Column(name = "distance", nullable = false)
    private double distance; //Значение поля должно быть больше 1

    @Column(name = "rating", nullable = false)
    private float rating; //Значение поля должно быть больше 0

}
