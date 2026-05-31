package com.sharad.springBatch;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.NonTransientResourceException;
import org.springframework.batch.item.ParseException;
import org.springframework.batch.item.UnexpectedInputException;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

@Component
public class EmployeeReader  {

    @Bean(name = "reader")
    public FlatFileItemReader<Employee> employeeReader() {

        return new FlatFileItemReaderBuilder<Employee>()
                .name("employeeReader")
                .resource(new ClassPathResource("employees.csv"))
                .delimited()
                .delimiter(",")
                .names(
                        "id",
                        "name",
                        "email",
                        "salary"
                )
                .targetType(Employee.class)
                .linesToSkip(1)
                .build();
    }
}


