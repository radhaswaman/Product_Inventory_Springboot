package com.inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories(basePackages = "com.inventory.repository")
public class ProductInventoryMSApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductInventoryMSApplication.class, args);
    }

}
