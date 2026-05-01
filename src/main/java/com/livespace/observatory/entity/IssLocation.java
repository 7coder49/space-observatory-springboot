package com.livespace.observatory.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "iss_history")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IssLocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double latitude;
    private Double longitude;
    private Double speed; // Calculated speed in km/h
    private LocalDateTime timestamp;
}
