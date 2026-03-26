package com.chennai.insurance.company.customer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
	
	@Bean
	public OpenAPI description() {
		return new OpenAPI().info(
				new Info().title("Customer API")
				.description("This Project is about Insurance")
				.version("V2"));
	}

}
