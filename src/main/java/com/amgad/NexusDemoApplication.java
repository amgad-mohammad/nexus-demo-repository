package com.amgad;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class NexusDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(NexusDemoApplication.class, args);
    }


    @RequestMapping("/")
    public ResponseEntity<String> welcome() {
        return ResponseEntity.ok("Welcome to Nexus Repository Manager");
    }

}
