package com.digitalmoney.apitransactions;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
@ConfigurationPropertiesScan("com.digitalmoney.apitransactions")
public class ApiTransactionsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiTransactionsApplication.class, args);
    }
}
