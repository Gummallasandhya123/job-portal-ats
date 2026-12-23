package com.sandhya.ats.controller;

import com.sandhya.ats.entity.Job;
import com.sandhya.ats.service.AtsService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final AtsService atsService;

    public JobController(AtsService atsService) {
        this.atsService = atsService;
    }

    @GetMapping
    public List<Job> getAll() { return atsService.getAllJobs(); }

    @PostMapping
    public Job create(@RequestBody Job job) { return atsService.saveJob(job); }
}