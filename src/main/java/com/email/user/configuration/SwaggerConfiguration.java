package com.email.user.configuration;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.email.user.util.AppConstants;


@Configuration
public class SwaggerConfiguration {

	
	@Bean
	public GroupedOpenApi controllerApi()
	{
	        return GroupedOpenApi.builder()
	                .group(AppConstants.STUDENT_MANAGEMENT)
	                .packagesToScan(AppConstants.CONTROLLER_URL) // Specify the package to scan
	                .build();
	 }
}
