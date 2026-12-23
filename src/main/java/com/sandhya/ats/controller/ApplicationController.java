package com.sandhya.ats.controller;

import com.sandhya.ats.entity.Application;
import com.sandhya.ats.service.AtsService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    private final AtsService atsService;

    public ApplicationController(AtsService atsService) {
        this.atsService = atsService;
    }

    @GetMapping
    public List<Application> getAll() { return atsService.getAllApplications(); }

    @PostMapping
    public Application create(@RequestBody Application application) { return atsService.saveApplication(application); }
}