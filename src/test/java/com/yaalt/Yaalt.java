package com.yaalt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Yaalt {

    public static void main(String[] args){
        SpringApplication.run(Yaalt.class, args);
    }

    @Bean
    public Yaalt restAuthentication() {
        return new Yaalt();
    }
}
