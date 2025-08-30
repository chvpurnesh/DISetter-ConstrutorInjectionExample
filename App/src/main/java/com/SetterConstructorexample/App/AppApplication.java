package com.SetterConstructorexample.App;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class AppApplication {

	public static void main(String[] args)
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");

        Dev obj=(Dev) context.getBean("Dev", Dev.class);
        obj.setAge(12);
        System.out.println(obj.getAge());
	}

}
