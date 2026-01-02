package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
@SpringBootApplication
@RestController
public class DemoApplication {

	public static void main(String[] args) {

		SpringApplication.run(DemoApplication.class, args);
	}

//http://localhost:8080/api/v1/student/1?name=Maria&email=maria@gmail.com
	//java -jar demo-0.0.1-SNAPSHOT.jar --server.port=8081
}
