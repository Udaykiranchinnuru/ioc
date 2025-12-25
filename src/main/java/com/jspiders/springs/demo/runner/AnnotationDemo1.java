package com.jspiders.springs.demo.runner;

import com.jspiders.springs.demo.AppConfig;
import com.jspiders.springs.demo.Sample;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AnnotationDemo1 {
    public static void main(String[] args) {
        System.out.println("pstarts");
        AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
        Sample s1=context.getBean("sample",Sample.class);

      s1.showvalue();
      s1.increament();
      s1.showvalue();
        System.out.println("pe");
    }
}
