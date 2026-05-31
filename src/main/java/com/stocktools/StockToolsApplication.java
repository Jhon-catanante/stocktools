package com.stocktools;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class StockToolsApplication {
    public static void main(String[] args) {
        SpringApplication.run(StockToolsApplication.class, args);
    }
}
