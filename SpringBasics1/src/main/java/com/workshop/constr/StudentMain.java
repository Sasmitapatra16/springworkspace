package com.workshop.constr;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class StudentMain {
    public static void main(String[] args) {
        // Scan the package to find @Component classes
        ApplicationContext context = new AnnotationConfigApplicationContext("com.workshop.constr");

        // Get the Student bean from Spring context
        Student student = context.getBean(Student.class);

        // Print Student object
        System.out.println(student);
    }
}
