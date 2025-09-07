package com.workshop.constr;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@PropertySource("classpath:application.properties")
public class Student {

    private String studentName;
    private String city;
    private Department department;

    // constructor injection for Department
    public Student(Department department) {
        this.department = department;
    }

    public String getStudentName() {
        return studentName;
    }

    @Value("${student.name}")
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getCity() {
        return city;
    }

    @Value("${student.city}")
    public void setCity(String city) {
        this.city = city;
    }

    public Department getDepartment() {
        return department;
    }

    // No @Value here, dependency injected via constructor
    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Student [studentName=" + studentName + ", city=" + city + ", department=" + department + "]";
    }
}
