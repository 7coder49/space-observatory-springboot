package com.livespace.observatory.controller;

import com.livespace.observatory.entity.LaunchCache;
import com.livespace.observatory.service.MissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/missions")
@RequiredArgsConstructor
public class MissionController {
    private final MissionService missionService;

    @GetMapping("/recent")
    public List<LaunchCache> getRecentMissions() {
        return missionService.getRecentLaunches();
    }
}
