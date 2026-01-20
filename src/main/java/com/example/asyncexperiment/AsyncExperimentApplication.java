package com.example.asyncexperiment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync(proxyTargetClass = true)  // Force CGLIB proxies instead of JDK proxies
public class AsyncExperimentApplication {

    public static void main(String[] args) {
        SpringApplication.run(AsyncExperimentApplication.class, args);
    }

}
