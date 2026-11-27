package org.example.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class NotificationService implements BeanNameAware, ApplicationContextAware, InitializingBean
{
    @Value("${sever.port:8080}")
    private Integer serverPort;

    public NotificationService()
    {
        System.out.println("NotificationService constructor");
    }

    // Aware interface is used to get the bean name of the class which is implementing this interface. This is useful when we want to know the name of the bean which is being created by Spring IOC container. The setBeanName() method is called by Spring IOC container after the bean is created and the name of the bean is passed as an argument to this method.
    @Override
    public void setBeanName(String name)
    {
        System.out.println("Bean name is : " + name);
    }

    @Override
    public void setApplicationContext(org.springframework.context.ApplicationContext applicationContext) throws org.springframework.beans.BeansException
    {
        System.out.println("ApplicationContext is : " + applicationContext);
    }

    @PostConstruct
    public void initMethodAfterConstructor()
    {
        System.out.println("PaymentService Initialized completely after constructor and dependency injection.");
    }

    @Override
    public void afterPropertiesSet() throws Exception
    {
        if(serverPort != 8080) System.out.println("Server port is : " + serverPort);
        else System.out.println("Old port is being used. Please change the port in application.properties file.");
    }

    public void notifyUser(String message)
    {
        System.out.println(message);
    }

    @PreDestroy
    public void destroy()
    {
        System.out.println("NotificationService bean is being destroyed.");
    }
}