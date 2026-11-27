package org.example.beanscopes;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype") // u can use this also @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class ClientService
{
    static int counter = 0;

    public ClientService()
    {
        System.out.println("ClientService Object Created -> " + ++counter);
    }
}