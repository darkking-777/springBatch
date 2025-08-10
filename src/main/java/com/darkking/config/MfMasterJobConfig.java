package com.darkking.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class MfMasterJobConfig {

    @Bean
    public Job mfMasterJob(JobRepository jobRepository,
                           Step mfMasterStep) {
        return new JobBuilder("mfMasterJob", jobRepository)
                .start(mfMasterStep)
                .build();
    }

    @Bean
    public Step mfMasterStep(JobRepository jobRepository,
                             PlatformTransactionManager batchTransactionManager,
                             SimpleTasklet tasklet) {
        return new StepBuilder("mfMasterStep", jobRepository)
                .tasklet(tasklet, batchTransactionManager)
                .build();
    }
}
