package com.sharad.springBatch;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;

import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@RequiredArgsConstructor
public class EmployeeBatchConfig {

    private final FlatFileItemReader<Employee> employeeReader;
    private final EmployeeProcessor employeeProcessor;
    //private final RepositoryItemWriter<Employee> employeeWriter;
    private final JdbcBatchItemWriter<Employee> employeeWriter;
    private final MyJobListener listener;

    @Bean
    public Step employeeStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {

        return new StepBuilder("employeeStep-1", jobRepository)
                .<Employee, Employee>chunk(100, transactionManager)
                .reader(employeeReader)
                .processor(employeeProcessor)
                .writer(employeeWriter)
                .build();
    }

    @Bean
    public Job employeeJob(JobRepository jobRepository, Step employeeStep) {

        return new JobBuilder("employeeJob", jobRepository)
               // .incrementer(new RunIdIncrementer())
                .listener(listener)
                .start(employeeStep)
                .build();
    }
}


/*



    *//* JOB Listener
    *   -already created just call here
    * *//*
    @Bean
    public JobExecutionListener listener() {
        return new MyJobListener();
    }

    @Bean
    public Step employeeStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        int chunkSize = 1000;
        return new StepBuilder("employeeStep-1",
                jobRepository)
                .<Employee, Employee> chunk(100,transactionManager)
                .reader(employeeReader())
                .processor(employeeProcessor())
                .writer(employeeWriter())
                .build();
    }
*/


