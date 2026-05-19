package com.ordering.food;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = {
    "com.ordering.food.Entity"
})
@EnableJpaRepositories(basePackages = {
    "com.ordering.food.repository"
})
@ComponentScan(basePackages = {
    "com.ordering.food.controller",
    "com.ordering.food.service",
    "com.ordering.food.security",
    "com.ordering.food.utils",
    "com.ordering.food.config"
})
public class FoodApplication {

    public static void main(String[] args) {
        SpringApplication.run(FoodApplication.class, args);
    }

}