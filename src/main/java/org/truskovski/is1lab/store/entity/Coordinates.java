package org.truskovski.is1lab.store.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Cacheable
@org.hibernate.annotations.Cache(usage = org.hibernate.annotations.CacheConcurrencyStrategy.READ_WRITE)
public class Coordinates {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "x", nullable = false)
    @Max(value = 755)
    private Float x; //Максимальное значение поля: 755, Поле не может быть null

    @Column(name = "y", nullable = false)
    @Max(value = 925)
    private Double y; //Максимальное значение поля: 925, Поле не может быть null
}
