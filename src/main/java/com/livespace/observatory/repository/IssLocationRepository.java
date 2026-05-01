package com.livespace.observatory.repository;

import com.livespace.observatory.entity.IssLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IssLocationRepository extends JpaRepository<IssLocation, Long> {
    @Query("SELECT i FROM IssLocation i ORDER BY i.timestamp DESC LIMIT 50")
    List<IssLocation> findTop50ByOrderByTimestampDesc();
}
