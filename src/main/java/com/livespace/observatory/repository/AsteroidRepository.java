package com.livespace.observatory.repository;

import com.livespace.observatory.entity.Asteroid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AsteroidRepository extends JpaRepository<Asteroid, Long> {
    List<Asteroid> findAllByOrderByHazardScoreDesc();
}
