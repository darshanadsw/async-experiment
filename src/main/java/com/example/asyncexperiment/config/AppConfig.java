package com.example.asyncexperiment.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.task.ThreadPoolTaskExecutorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.Executor;

@Configuration
public class AppConfig {

    @Value("${min.pool.size:2}")
    public int minPoolSize;

    @Value("${max.pool.size:4}")
    public int maxPoolSize;

    @Value("${queue.size:3}")
    public int queueSize;

//    @Bean("myTaskFoolExecutor")
//    public Executor taskPoolExecutor() {
//        return new ThreadPoolTaskExecutorBuilder()
//                .corePoolSize(minPoolSize)
//                .maxPoolSize(maxPoolSize)
//                .queueCapacity(queueSize)
//                .threadNamePrefix("MyThread")
//                .build();
//    }

}
