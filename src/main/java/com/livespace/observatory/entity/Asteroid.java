package com.livespace.observatory.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "asteroids")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Asteroid {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nasaId;
    private String name;
    private Double diameterMin; // meters
    private Double diameterMax; // meters
    private Double velocity; // km/h
    private Double distance; // km
    private Double hazardScore; // Custom calculated score
    private boolean isPotentiallyHazardous;
    private LocalDateTime closeApproachDate;
}
