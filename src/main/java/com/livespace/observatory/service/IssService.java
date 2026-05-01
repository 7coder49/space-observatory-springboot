package com.livespace.observatory.service;

import com.livespace.observatory.client.IssClient;
import com.livespace.observatory.entity.IssLocation;
import com.livespace.observatory.repository.IssLocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IssService {
    private final IssLocationRepository repository;
    private final IssClient issClient;

    public void trackIss() {
        issClient.getIssLocation().subscribe(response -> {
            Double lat = Double.parseDouble(response.getPosition().getLatitude());
            Double lon = Double.parseDouble(response.getPosition().getLongitude());
            
            IssLocation lastLocation = repository.findTop50ByOrderByTimestampDesc().stream().findFirst().orElse(null);
            Double speed = calculateSpeed(lastLocation, lat, lon);

            IssLocation newLocation = IssLocation.builder()
                    .latitude(lat)
                    .longitude(lon)
                    .speed(speed)
                    .timestamp(LocalDateTime.now())
                    .build();

            repository.save(newLocation);
        });
    }

    public List<IssLocation> getHistory() {
        return repository.findTop50ByOrderByTimestampDesc();
    }

    private Double calculateSpeed(IssLocation last, Double currentLat, Double currentLon) {
        if (last == null) return 27600.0; // Average ISS speed in km/h

        double earthRadius = 6371; // km
        double dLat = Math.toRadians(currentLat - last.getLatitude());
        double dLon = Math.toRadians(currentLon - last.getLongitude());
        
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                   Math.cos(Math.toRadians(last.getLatitude())) * Math.cos(Math.toRadians(currentLat)) *
                   Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        double distance = earthRadius * c;

        long seconds = Duration.between(last.getTimestamp(), LocalDateTime.now()).getSeconds();
        if (seconds <= 0) return 27600.0;
        
        return (distance / seconds) * 3600; // km/h
    }
}
