package com.example.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeApplication.class, args);
	}

}

//http://localhost:8080/h2-console
//http://localhost:8080/employees
//jdbc:h2:mem:testdb:WORKBENCH USERNAME