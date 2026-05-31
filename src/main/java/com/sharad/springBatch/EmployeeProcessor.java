package com.sharad.springBatch;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.context.annotation.Configuration;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;

@Configuration
@Slf4j
public class EmployeeProcessor implements ItemProcessor<Employee, Employee> {

    @Override
    public  Employee process(Employee item) throws Exception {

        log.info("Processing employee {}", item.getId());
        if(item.getSalary()<=0){
            log.warn("Invalid employee salary {}",item.getSalary());
            return null;
        }
        item.setName(item.getName().toUpperCase());
        item.setSalary(item.getSalary()*1.10);

        return item;
    }
}

