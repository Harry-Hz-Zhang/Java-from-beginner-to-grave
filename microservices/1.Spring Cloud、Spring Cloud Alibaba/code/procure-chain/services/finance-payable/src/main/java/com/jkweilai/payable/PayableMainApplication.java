package com.jkweilai.payable;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan(basePackages = "com.jkweilai.payable.mapper")
@SpringBootApplication
public class PayableMainApplication {
    public static void main(String[] args) {
        SpringApplication.run(PayableMainApplication.class, args);
    }
}
