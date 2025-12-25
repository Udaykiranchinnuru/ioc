package com.jspiders.springs.demo.runner;

import com.jspiders.springs.demo.AppConfig;
import com.jspiders.springs.demo.model.Employee;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AnnotationDemo2 {
    public static void main(String[] args) {
        System.out.println("pe");
        AnnotationConfigApplicationContext context= new AnnotationConfigApplicationContext(AppConfig.class);

        Employee emp =context.getBean("employee",Employee.class);
        System.out.println(emp.getId());
        System.out.println(emp.getAddress());
        System.out.println(emp.getContact());

        System.out.println("p ends");
    }
}
