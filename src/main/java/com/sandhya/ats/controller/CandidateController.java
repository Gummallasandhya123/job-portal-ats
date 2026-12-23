package com.sandhya.ats.controller;

import com.sandhya.ats.entity.Candidate;
import com.sandhya.ats.service.AtsService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {
    private final AtsService atsService;

    public CandidateController(AtsService atsService) {
        this.atsService = atsService;
    }

    @GetMapping
    public List<Candidate> getAll() { return atsService.getAllCandidates(); }

    @PostMapping
    public Candidate create(@RequestBody Candidate candidate) { return atsService.saveCandidate(candidate); }
}