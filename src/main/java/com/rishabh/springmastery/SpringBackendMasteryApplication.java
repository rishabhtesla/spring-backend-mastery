package com.rishabh.springmastery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/** Entry point that enables auto-configuration, component scanning, and typed settings. */
@SpringBootApplication
@ConfigurationPropertiesScan
public class SpringBackendMasteryApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringBackendMasteryApplication.class, args);
    }
}
