package com.lms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "Library Management System",
								version = "1.0",
								description = "This App Contains REST-APIs related to Library Management System")
				,servers = {@Server(url = "http://localhost:8080",description = "localhost")}
		)
public class LibraryManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryManagementSystemApplication.class, args);
	}
}
/*
 * Swagger Documentation :open api
 * documents our app
 * 
 * <dependency>
<groupId>org.springdoc</groupId>
<artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
<version>2.7.0</version>
</dependency>

start app
in browser 'http://localhost:8080/swagger-ui/index.html'
 * 
 * api info has to be documentated : shared
 * -other developer
 * -testers
 * -front end dev
 * 
 * 
 * 
 */


