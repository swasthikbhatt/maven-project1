package org.example.dynamicbeans;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Qualifier("onlineOrderBean")
@Component
public class OnlineOrder implements Order
{
    public OnlineOrder()
    {
        System.out.println("Online order initialized...");
    }

    public void createOrder()
    {
        System.out.println("Online order created...");
    }
}