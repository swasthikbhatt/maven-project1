package org.example.dynamicbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class FacilityService
{
    @Qualifier("onlineOrderBean")
    @Autowired
    Order order1;

    @Qualifier("offlineOrderBean")
    @Autowired
    Order order2;

    public void orderFacility(Boolean isOnlineOrder)
    {
        if(isOnlineOrder) order1.createOrder();
        else order2.createOrder();
    }
}