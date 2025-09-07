package com.workshop.basics;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.workshop.basics") // tells Spring to scan for @Component in this package
public class AppConfig {
}
