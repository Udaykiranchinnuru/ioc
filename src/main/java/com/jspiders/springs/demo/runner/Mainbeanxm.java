package com.jspiders.springs.demo.runner;

import com.jspiders.springs.demo.Sample;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Mainbeanxm {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
        Sample s1=context.getBean("sample",Sample.class);

        s1.showvalue();
        s1.increament();
        s1.showvalue();
        System.out.println("program is succesffuly running with beans");
    }
}
