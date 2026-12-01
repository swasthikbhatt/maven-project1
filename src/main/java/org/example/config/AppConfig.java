package org.example.config;

import org.example.User;
import org.example.beanscopes.BookService;
import org.example.beanscopes.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/*
    If we don't give ("org.example") to @ComponentScan it will search in package where AppConfig is present package org.example.config.
    So OrderService and PaymentService class it will not be able to scan as package is org.example.service.
 */
@Configuration
@ComponentScan("org.example")
public class AppConfig
{
    @Bean
    public User createUserClassBeanAndGiveItToIocContainerToStoreAndManageWhileReadingAppConfigClass()
    {
        return new User("swasthik", 23);
    }

    @Bean(name = "userBeanCreatedBySwasthik")
    public User createUserBean()
    {
        return new User("swasthik", 23);
    }

    @Bean(name = "bookServiceBean1")
    public BookService createBookService()
    {
        return new BookService();
    }

    @Bean(name = "bookServiceBean2")
    public BookService createBookServiceNew()
    {
        return new BookService();
    }
}