package com.example.demo_day_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoDay1Application {

	/*
	@Component is the generic stereotype annotation in Spring for any managed bean,
	 whereas @Service and @Repository are specialized versions of it used to indicate specific
	  architectural layers. @Service marks classes holding business logic,
	   while @Repository designates the data access layer and adds automatic translation
	    of database-specific exceptions into Spring's unified DataAccessException hierarchy.
	*/
	public static void main(String[] args) {
		SpringApplication.run(DemoDay1Application.class, args);
	}

}
