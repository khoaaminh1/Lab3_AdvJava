package com.dev.spring.core.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("Config.xml");

        Book book = ctx.getBean(Book.class);
        System.out.println(book);
    }
}
