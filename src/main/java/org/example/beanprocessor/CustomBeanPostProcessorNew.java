package org.example.beanprocessor;

import org.example.service.NotificationService;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class CustomBeanPostProcessorNew implements BeanPostProcessor
{
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName)
    {
        if (bean instanceof NotificationService)
        {
            System.out.println("Pre Initialization: " + beanName);
            System.out.println("Validation 2...");
        }
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName)
    {
        if (bean instanceof NotificationService) System.out.println("Post Initialization: " + beanName);
        return bean;
    }
}