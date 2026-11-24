package org.example.payment;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class UPIPayment implements PaymentService
{
    @Override
    public void pay()
    {
        System.out.println("Payment through UPI");
    }
}