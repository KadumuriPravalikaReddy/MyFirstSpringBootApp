package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class MyFirstSpringBootApplication {
@GetMapping("/cse")
public String cse() 
{
   return "welcome to cse Department";	
}
@GetMapping("/ece")
public String ece()
{
	return "Welcome to ECE Department";
}

	public static void main(String[] args) {
		SpringApplication.run(MyFirstSpringBootApplication.class, args);
	}

}
