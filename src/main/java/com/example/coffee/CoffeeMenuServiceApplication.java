package com.example.coffee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * จุดเริ่มต้นของแอป
 * @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
 * ComponentScan จะไล่สแกนหา @Service / @RestController ใน package นี้และ sub-package ทั้งหมด
 */
@SpringBootApplication
public class CoffeeMenuServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CoffeeMenuServiceApplication.class, args);
    }
}
