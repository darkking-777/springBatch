package com.darkking.config;

import com.darkking.entity.Student;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.batch.item.database.builder.JpaPagingItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import jakarta.persistence.EntityManagerFactory;

@Configuration
public class SimpleJobConfig {

    // Job definition
    @Bean("simpleJob")
    public Job studentProcessingJob(JobRepository jobRepository,
                                    Step studentProcessingStep) {
        return new JobBuilder("studentProcessingJob", jobRepository)
                .start(studentProcessingStep)
                .build();
    }

    // Step with Reader-Processor-Writer only
    @Bean
    public Step studentProcessingStep(JobRepository jobRepository,
                                      PlatformTransactionManager transactionManager,
                                      JpaPagingItemReader<Student> studentReader,
                                      StudentProcessor studentProcessor,
                                      StudentWriter studentWriter) {
        return new StepBuilder("studentProcessingStep", jobRepository)
                .<Student, Student>chunk(10, transactionManager) // Process 10 items per chunk
                .reader(studentReader)
                .processor(studentProcessor)
                .writer(studentWriter)
                .build();
    }

    // JPA Reader configuration
    @Bean
    public JpaPagingItemReader<Student> studentReader(EntityManagerFactory entityManagerFactory) {
        return new JpaPagingItemReaderBuilder<Student>()
                .name("studentReader")
                .entityManagerFactory(entityManagerFactory)
                .queryString("SELECT s FROM Student s ORDER BY s.id") // JPQL query
                .pageSize(10) // Matches chunk size
                .build();
    }
}