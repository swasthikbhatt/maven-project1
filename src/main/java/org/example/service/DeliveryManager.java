package org.example.service;

import org.example.delivery.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class DeliveryManager
{
    DeliveryService deliveryService;

    /* Which implementation will Spring inject?
       PostalDelivery
       Because @Qualifier explicitly selects the bean at the injection point.
       Even though AmazonDelivery has @Primary, PostalDelivery gets injected.
       @Qualifier = Choose a specific implementation during injection.
     */
    @Autowired
    public void DeliveryManager(@Qualifier("postal") DeliveryService deliveryService)
    {
        this.deliveryService = deliveryService;
    }

    public void showMessage()
    {
        deliveryService.makeDelivery();
        System.out.println("Delivery completed");
    }
}