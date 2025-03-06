package com.inspark.sabeel;

import org.springframework.boot.SpringApplication;

public class TestSabeelApplication {

    public static void main(String[] args) {
        SpringApplication.from(SabeelApplication::main)
                .with(TestcontainersConfiguration.class)
                .run(args);
    }
}
