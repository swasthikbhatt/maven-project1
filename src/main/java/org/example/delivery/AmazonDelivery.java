package org.example.delivery;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Qualifier("amazon")
@Primary
@Component("amazon_bean")
public class AmazonDelivery implements DeliveryService
{
    @Override
    public void makeDelivery()
    {
        System.out.println("Amazon delivery");
    }
}