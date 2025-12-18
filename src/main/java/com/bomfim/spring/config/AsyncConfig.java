package com.bomfim.spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.AsyncTaskExecutor;
import org.springframework.core.task.VirtualThreadTaskExecutor;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration
@EnableAsync
public class AsyncConfig {

    @Bean("asyncExecutor")
    public AsyncTaskExecutor customTaskExecutor() {
        return new VirtualThreadTaskExecutor("MyCustomAsync-");
    }

}
