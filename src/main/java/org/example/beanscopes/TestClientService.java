package org.example.beanscopes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TestClientService
{
    @Autowired
    private ClientService clientService1;

    @Autowired
    private ClientService clientService2;

    public void test()
    {
        System.out.println(clientService1 == clientService2);
    }
}