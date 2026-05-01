package com.livespace.observatory.controller;

import com.livespace.observatory.entity.IssLocation;
import com.livespace.observatory.service.IssService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/iss")
@RequiredArgsConstructor
public class IssController {
    private final IssService issService;

    @GetMapping("/history")
    public List<IssLocation> getIssHistory() {
        return issService.getHistory();
    }
}
