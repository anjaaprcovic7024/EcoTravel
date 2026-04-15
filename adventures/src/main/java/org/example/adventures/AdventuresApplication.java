package org.example.adventures;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients
public class AdventuresApplication {

    public static void main(String[] args) {
        SpringApplication.run(AdventuresApplication.class, args);
    }

}
