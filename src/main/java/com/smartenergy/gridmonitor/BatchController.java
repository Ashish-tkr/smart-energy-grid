package com.smartenergy.gridmonitor;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/batch")
public class BatchController {

    private final JobLauncher jobLauncher;
    private final Job anomalyJob;

    public BatchController(JobLauncher jobLauncher, Job anomalyJob) {
        this.jobLauncher = jobLauncher;
        this.anomalyJob = anomalyJob;
    }

    @PostMapping("/run")
    public String runBatch() throws Exception {
        jobLauncher.run(anomalyJob, new JobParameters());
        return "Batch job started";
    }
}