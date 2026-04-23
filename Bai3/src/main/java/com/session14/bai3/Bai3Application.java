package com.session14.bai3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class Bai3Application {
    public static void main(String[] args) {
        SpringApplication.run(Bai3Application.class, args);
    }
}
