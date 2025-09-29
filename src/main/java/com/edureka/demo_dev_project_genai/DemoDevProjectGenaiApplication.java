package com.edureka.demo_dev_project_genai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoDevProjectGenaiApplication {

public static void main(String[] args) {
SpringApplication.run(DemoDevProjectGenaiApplication.class, args);
}

@GetMapping("/")
public String hello() {
return "<h1>Hello There!!! Welcome to my project</h1>";
}
}

