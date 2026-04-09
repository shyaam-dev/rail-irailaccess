package com.train.iRailAccess.swagger;

import org.springframework.context.annotation.Bean;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

public class SwaggerConfig {
	@Bean
	public OpenAPI customOpenAPI()
	{
		return new OpenAPI().info(new Info()
				.title("Track Maintenance API" ).version("1.0")
				.description("API documentation for Track Maintenance Management")
				.contact(new Contact()
						.name("Support Team").email("support@gmail.com")));
	}

}
