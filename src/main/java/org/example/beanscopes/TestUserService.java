package org.example.beanscopes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TestUserService
{
    @Autowired
    private UserService userService1;

    @Autowired
    private UserService userService2;

    public void test()
    {
        System.out.println(userService1 == userService2);
    }
}