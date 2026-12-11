package org.example.dynamicbeans;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Qualifier("offlineOrderBean")
@Component
public class OfflineOrder implements Order
{
    public OfflineOrder()
    {
        System.out.println("Offline order initialized...");
    }

    public void createOrder()
    {
        System.out.println("Offline order created...");
    }
}