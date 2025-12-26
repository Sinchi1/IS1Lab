package org.truskovski.is1lab.store.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Cache;

import javax.validation.constraints.Min;
import javax.validation.constraints.Size;
import java.time.ZonedDateTime;

@Entity
@Table
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Route {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id; //Поле не может быть null, Значение поля должно быть больше 0, Значение этого поля должно быть уникальным, Значение этого поля должно генерироваться автоматически

    @Column(name = "name", nullable = false)
    @Size(min = 1)
    private String name; //Поле не может быть null, Строка не может быть пустой
    
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Coordinates_id")
    private Coordinates coordinates; //Поле не может быть null

    @Column(name = "creationDate", nullable = false, updatable = false)
    private ZonedDateTime creationDate; //Поле не может быть null, Значение этого поля должно генерироваться автоматически

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Location_id_from")
    private Location from; //Поле может быть null

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Location_id_to", nullable = false)
    private Location to; //Поле не может быть null

    @Column(name = "distance", nullable = false)
    @Min(value = 1)
    private double distance; //Значение поля должно быть больше 1

    @Column(name = "rating", nullable = false)
    @Min(value = 0)
    private float rating; //Значение поля должно быть больше 0

    @PrePersist
    public void prePersist() {
        if (creationDate == null) {
            creationDate = java.time.ZonedDateTime.now();
        }
    }
}
