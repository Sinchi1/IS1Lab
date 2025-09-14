package org.truskovski.is1lab.store.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CoordinatesEntity {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "x", nullable = false)
    private Float x; //Максимальное значение поля: 755, Поле не может быть null

    @Column(name = "y", nullable = false)
    private Double y; //Максимальное значение поля: 925, Поле не может быть null
}
