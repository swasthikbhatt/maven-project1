package org.example.service;

import org.example.payment.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService
{
    final PaymentService paymentService;
    NotificationService notificationService;

    // field injection
    @Autowired
    LocationService locationService;

    // Constructor injection -> Not mandatory here as we have only 1 constructor, of more than 1 then we must specify the annotation.
    @Autowired
    public OrderService(PaymentService paymentService)
    {
        this.paymentService = paymentService;
    }

    // setter injection
    @Autowired
    public void setNotificationService(NotificationService notificationService)
    {
        this.notificationService = notificationService;
    }

    public void placeOrder()
    {
        paymentService.pay();
        locationService.selectMapLocation("Karntaka:Banglore:BTMLayout");
        System.out.println("Order process completed.");
        notificationService.notifyUser("Order notified successfully.");
    }
}