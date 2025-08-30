package com.SetterConstructorexample.App;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer
{
    public void compile()
    {
        System.out.println("this code is compiled");
    }
}
