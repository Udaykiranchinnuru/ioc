package com.jspiders.springs.demo;


import org.springframework.stereotype.Component;

@Component
public class Sample {
    private int a=20;


    public void increament(){
        a++;
    }
    public void decreament(){
        a--;
    }
    public  void showvalue(){
        System.out.println(a);
    }
}
