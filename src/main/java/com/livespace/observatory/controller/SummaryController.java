package com.livespace.observatory.controller;

import com.livespace.observatory.service.AiInsightService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/insights")
@RequiredArgsConstructor
public class SummaryController {
    private final AiInsightService aiInsightService;

    @GetMapping("/summary")
    public Map<String, String> getSummary() {
        return Map.of("summary", aiInsightService.generateSummary());
    }
}
