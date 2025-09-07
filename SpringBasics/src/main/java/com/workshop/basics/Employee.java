package com.workshop.basics;

import org.springframework.stereotype.Component;

@Component // tells Spring to register this class as a bean
public class Employee {
    private String name = "John Doe";

    public void display() {
        System.out.println("Employee name: " + name);
    }
}
