package com.example.demo1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class TestCont {
	
	@GetMapping("/") // Maps HTTP GET requests to the /hello path
    public String sayHello() {
        return "Hello Spring Boot GET Request!";
        
        


}
}
