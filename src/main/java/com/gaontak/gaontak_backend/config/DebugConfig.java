package com.gaontak.gaontak_backend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.TimeZone;

@Configuration
public class DebugConfig {

    @Bean
    CommandLineRunner timezoneDebug() {
        return args -> {
            System.out.println("TimezoneOfApplication= " + TimeZone.getDefault().getID());
        };
    }

    @Bean
    CommandLineRunner systemoutput() {
        return args -> {
            System.out.println("ApplicationIsRunning");
        };
    }
}
