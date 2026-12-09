package com.jkweilai.orchestrator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;

// 启用FeignClient（只要有它，项目启动的时候，就会自动去扫描带有 @FeignClient 注解的类）
@EnableFeignClients
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class OrchestratorMainApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrchestratorMainApplication.class, args);
    }
}
