package com.workshop;


import java.util.stream.Stream;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
	
public class EmployeeMain{
    public static void main(String[] args) {
    	//create the IoCContainer
        ApplicationContext context = new AnnotationConfigApplicationContext("com.workshop");
        // get the java object that is the spring bean
        Employee employee = (Employee)context.getBean("employee");
        System.out.println(employee);
        // beans created the IoCContainer
       String[] beanNames= context.getBeanDefinitionNames();
       //convert to stream and iterate
       Stream.of(beanNames).forEach(System.out::println);
       
       //get the java object that is the spring bean
       //Employee employee=(Employee)context.getBean("employee");
       //System.out.println(employee);
       Employee employee1=context.getBean("employee",Employee.class);
       System.out.println(employee1);
    }
}
