package com.sharad.springBatch;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class MyJobListener implements JobExecutionListener {

    @Override
    public void beforeJob(JobExecution jobExecution) {
        System.out.println("Job started date and time  : "+ new Date());
        System.out.println("Status at starting : "+ jobExecution.getStatus());
    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        System.out.println("Job ended date and time  : "+ new Date());
        System.out.println("Status at ending : "+ jobExecution.getStatus());

    }

}
