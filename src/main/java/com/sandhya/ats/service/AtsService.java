package com.sandhya.ats.service;

import com.sandhya.ats.entity.Application;
import com.sandhya.ats.entity.Candidate;
import com.sandhya.ats.entity.Job;
import com.sandhya.ats.repository.ApplicationRepository;
import com.sandhya.ats.repository.CandidateRepository;
import com.sandhya.ats.repository.JobRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AtsService {
    private final JobRepository jobRepository;
    private final CandidateRepository candidateRepository;
    private final ApplicationRepository applicationRepository;

    public AtsService(JobRepository jobRepository,
                      CandidateRepository candidateRepository,
                      ApplicationRepository applicationRepository) {
        this.jobRepository = jobRepository;
        this.candidateRepository = candidateRepository;
        this.applicationRepository = applicationRepository;
    }

    public List<Job> getAllJobs() { return jobRepository.findAll(); }
    public Job saveJob(Job job) { return jobRepository.save(job); }

    public List<Candidate> getAllCandidates() { return candidateRepository.findAll(); }
    public Candidate saveCandidate(Candidate candidate) { return candidateRepository.save(candidate); }

    public List<Application> getAllApplications() { return applicationRepository.findAll(); }
    public Application saveApplication(Application application) { return applicationRepository.save(application); }
}