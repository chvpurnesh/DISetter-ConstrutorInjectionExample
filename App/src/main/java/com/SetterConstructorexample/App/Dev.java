package com.SetterConstructorexample.App;

public class Dev
{
    private int age;

    public int getAge()
    {
        return age;
    }

    public Dev(int age) {
        this.age = age;
    }

    public void setAge(int age)
    {
        this.age = age;
    }
    public void hello()
    {
        System.out.println("Call from Dev Class");
    }
}