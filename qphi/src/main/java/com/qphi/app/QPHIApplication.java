package com.qphi.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;

@SpringBootApplication
@CrossOrigin(origins = "*")
public class QPHIApplication {

    public static void main(String[] args) {
        SpringApplication.run(QPHIApplication.class, args);
    }

}
