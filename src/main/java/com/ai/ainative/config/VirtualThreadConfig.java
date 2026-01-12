package com.ai.ainative.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//创建虚拟线程池，并且把这个创建虚拟线程池的类交给spring容器管理
@Configuration
public class VirtualThreadConfig {
    @Bean("virtualExecutor")
    public ExecutorService virtualExecutor(){
        return Executors.newVirtualThreadPerTaskExecutor();//返回虚拟线程池
    }
}
