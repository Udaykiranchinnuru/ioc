package com.jspiders.springs.demo;

import com.jspiders.springs.demo.model.Employee;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DependencyInjectionDemo
{
    public static void main(String[] args) {
        System.out.println("ps");
        ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");

        Employee employee=context.getBean("employee",Employee.class);
       // System.out.println(employee.getContact());
        System.out.println("id: "+employee.getId());
        System.out.println("getname: "+employee.getName());
        System.out.println("salary: "+employee.getSalary());

        System.out.println("pe");
    }
}
