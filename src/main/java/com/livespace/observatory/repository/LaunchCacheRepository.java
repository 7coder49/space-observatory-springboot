package com.livespace.observatory.repository;

import com.livespace.observatory.entity.LaunchCache;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LaunchCacheRepository extends JpaRepository<LaunchCache, Long> {
}
