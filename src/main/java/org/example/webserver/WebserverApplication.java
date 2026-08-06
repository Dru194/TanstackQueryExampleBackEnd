package org.example.webserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
@CrossOrigin(origins = "http://localhost:5173/")
public class WebserverApplication {

    @RequestMapping("/")
    public Hello home(){
        return new Hello();
    }
    public static void main(String[] args) {
        SpringApplication.run(WebserverApplication.class, args);
    }

}
