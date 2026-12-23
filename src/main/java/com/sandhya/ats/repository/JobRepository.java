package com.sandhya.ats.repository;

import com.sandhya.ats.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {}