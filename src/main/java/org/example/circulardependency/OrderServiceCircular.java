package org.example.circulardependency;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderServiceCircular
{
    @Autowired
    private PaymentServiceCircular paymentServiceCircular;

    /* Circular dependency issue
    @Autowired
    public OrderServiceCircular(PaymentServiceCircular paymentServiceCircular)
    {
        this.paymentServiceCircular = paymentServiceCircular;
    }
    */

    public void placeOrder()
    {
        paymentServiceCircular.pay();
        System.out.println("Order process completed.");
    }

    public void getOrderDetails()
    {
        System.out.println("Order details...");
    }
}