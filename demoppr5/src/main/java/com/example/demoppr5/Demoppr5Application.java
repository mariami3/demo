package com.example.demoppr5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class Demoppr5Application {

	public static void main(String[] args) {
		SpringApplication.run(Demoppr5Application.class, args);
	}

}
