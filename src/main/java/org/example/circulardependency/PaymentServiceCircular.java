package org.example.circulardependency;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentServiceCircular
{
    @Autowired
    private OrderServiceCircular orderServiceCircular;

    /* Circular dependency issue
    @Autowired
    public PaymentServiceCircular(OrderServiceCircular orderServiceCircular)
    {
        this.orderServiceCircular = orderServiceCircular;
    }
    */

    void pay()
    {
        System.out.println("Payment Service Circular");
        orderServiceCircular.getOrderDetails();
    }
}