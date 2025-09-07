package com.workshop.basics;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class EmployeeMain {
    public static void main(String[] args) {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // safer way: ask for bean by class type, not by string name
        Employee emp = context.getBean(Employee.class);
        emp.display();
    }
}
