package com.example.asyncexperiment.config;

import lombok.RequiredArgsConstructor;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.AsyncConfigurer;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

@Configuration
@RequiredArgsConstructor
public class MyAsyncConfig implements AsyncConfigurer {

    @Value("${min.pool.size:2}")
    public int minPoolSize;

    @Value("${max.pool.size:4}")
    public int maxPoolSize;

    @Value("${queue.size:3}")
    public int queueSize;

    private final SimpleAsyncUncaughtExceptionHandler simpleAsyncUncaughtExceptionHandler;

    private ThreadPoolExecutor threadPoolExecutor;

    @Override
    public synchronized Executor getAsyncExecutor() {
        if(threadPoolExecutor == null) {
            threadPoolExecutor = new ThreadPoolExecutor(
                    minPoolSize,
                    maxPoolSize,
                    1,
                    TimeUnit.HOURS,
                    new ArrayBlockingQueue<>(queueSize),
                    new CustomThreadFactory());
        }
        return threadPoolExecutor;
    }

    @Override
    public AsyncUncaughtExceptionHandler getAsyncUncaughtExceptionHandler() {
        return simpleAsyncUncaughtExceptionHandler;
    }
}

class CustomThreadFactory implements ThreadFactory {

    private final AtomicInteger threadNumber = new AtomicInteger(1);

    @Override
    public Thread newThread(Runnable r) {
        Thread th = new Thread(r);
        th.setName("My Thread - " + threadNumber.getAndIncrement());
        return th;
    }
}
