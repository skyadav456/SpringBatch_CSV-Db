package com.sharad.springBatch;

import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.data.builder.RepositoryItemWriterBuilder;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

@Component
public class EmployeeWriter {
    @Autowired
    private EmployeeRepository employeeRepository;

   /* @Bean(name="writer")
    public RepositoryItemWriter<Employee> employeeWriter() {
        return new RepositoryItemWriterBuilder<Employee>()
                .repository(employeeRepository)
                .methodName("save")
                .build();
    }*/

    // for huge data use JdbcBatchItemWriter
    @Bean(name="writer")
    public JdbcBatchItemWriter<Employee> employeeWriter(DataSource datasource) {
        return new JdbcBatchItemWriterBuilder<Employee>()
                .dataSource(datasource)
                .sql("""
                       Insert into employee
                       (id,name,email,salary)
                       VALUES
                       (:id,:name,:email,:salary)
                        """)
                .beanMapped()
                .build();
    }

   /* @Bean
    public RepositoryItemWriter<Employee> writer(EmployeeRepository employeeRepository){
        RepositoryItemWriter<Employee> writer= new RepositoryItemWriter<>(employeeRepository);
        writer.setRepository(employeeRepository);
        writer.setMethodName("save");
        return  writer;
    }*/
}

