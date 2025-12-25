package com.jspiders.springs.demo.runner;

import com.jspiders.springs.demo.LifeCycleDemo;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main2 {
    public static void main(String[] args) {
        System.out.println("ps");
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        LifeCycleDemo lifeCycleDemo=context.getBean("lifecycle",LifeCycleDemo.class);
        System.out.println("prpgram ends");
    }
}
