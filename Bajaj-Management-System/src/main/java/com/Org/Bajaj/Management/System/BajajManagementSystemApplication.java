package com.Org.Bajaj.Management.System;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class BajajManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(BajajManagementSystemApplication.class, args);
		
		  
	}
	
	@Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
