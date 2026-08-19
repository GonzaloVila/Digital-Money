package com.digitalmoney.apicards;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
@ConfigurationPropertiesScan("com.digitalmoney.apicards")
public class ApiCardsApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiCardsApplication.class, args);
	}

}
