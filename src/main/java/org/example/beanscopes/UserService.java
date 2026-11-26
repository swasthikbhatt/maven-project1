package org.example.beanscopes;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class UserService
{
    static int counter = 0;

    public UserService()
    {
        System.out.println("UserService Object Created -> " + ++counter);
    }

    public void getUser()
    {
        System.out.println("Getting User...");
    }
}