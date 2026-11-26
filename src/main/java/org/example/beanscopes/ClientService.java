package org.example.beanscopes;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class ClientService
{
    static int counter = 0;

    public ClientService()
    {
        System.out.println("ClientService Object Created -> " + ++counter);
    }
}