package org.example.delivery;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Qualifier("postal")
@Component("postal_bean")
public class PostalDelivery implements DeliveryService
{
    @Override
    public void makeDelivery()
    {
        System.out.println("Postal delivery");
    }
}