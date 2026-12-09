package com.jkweilai.stock;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan(basePackages = "com.jkweilai.stock.mapper")
@SpringBootApplication
public class StockMainApplication {
    public static void main(String[] args) {
        SpringApplication.run(StockMainApplication.class, args);
    }
}
