package com.smartenergy.gridmonitor;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemReader;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.PlatformTransactionManager;
import java.util.Collections;

@Configuration
public class BatchConfig {

    @Bean
    public RepositoryItemReader<MeterReading> reader(MeterReadingRepository repository) {
        RepositoryItemReader<MeterReading> reader = new RepositoryItemReader<>();
        reader.setRepository(repository);
        reader.setMethodName("findAll");
        reader.setSort(Collections.singletonMap("id", Sort.Direction.ASC));
        reader.setPageSize(500);
        return reader;
    }

    @Bean
    public AnomalyProcessor processor() {
        return new AnomalyProcessor();
    }

    @Bean
    public RepositoryItemWriter<MeterReading> writer(MeterReadingRepository repository) {
        RepositoryItemWriter<MeterReading> writer = new RepositoryItemWriter<>();
        writer.setRepository(repository);
        writer.setMethodName("save");
        return writer;
    }

    @Bean
    public Step anomalyStep(JobRepository jobRepository,
                            PlatformTransactionManager transactionManager,
                            RepositoryItemReader<MeterReading> reader,
                            AnomalyProcessor processor,
                            RepositoryItemWriter<MeterReading> writer) {
        return new StepBuilder("anomalyStep", jobRepository)
                .<MeterReading, MeterReading>chunk(500, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public Job anomalyJob(JobRepository jobRepository, Step anomalyStep) {
        return new JobBuilder("anomalyJob", jobRepository)
                .start(anomalyStep)
                .build();
    }
}