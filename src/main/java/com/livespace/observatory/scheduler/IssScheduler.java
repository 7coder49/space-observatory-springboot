package com.livespace.observatory.scheduler;

import com.livespace.observatory.service.IssService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class IssScheduler {
    private final IssService issService;

    @Scheduled(fixedRate = 10000) // Every 10 seconds
    public void trackIss() {
        issService.trackIss();
    }
}
