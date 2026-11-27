package org.example.beanprocessor;

import org.example.service.NotificationService;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class CustomBeanPostProcessor implements BeanPostProcessor
{
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName)
    {
        if (bean instanceof NotificationService)
        {
            System.out.println("Before Initialization: " + beanName);
            System.out.println("Validation 1...");
        }
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName)
    {
        if (bean instanceof NotificationService) System.out.println("After Initialization: " + beanName);
        return bean;
    }
}