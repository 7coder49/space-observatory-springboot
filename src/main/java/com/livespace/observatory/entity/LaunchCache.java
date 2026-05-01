package com.livespace.observatory.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "launch_cache")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LaunchCache {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String missionName;
    private String rocketId;
    private LocalDateTime launchDate;
    private String details;
    private boolean success;
    private String patchImageUrl;
}
