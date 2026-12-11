package org.example;

import org.example.beanscopes.*;
import org.example.circulardependency.OrderServiceCircular;
import org.example.circulardependency.PaymentServiceCircular;
import org.example.config.AppConfig;
import org.example.delivery.DeliveryService;
import org.example.dynamicbeans.FacilityService;
import org.example.payment.PaymentService;
import org.example.service.DeliveryManager;
import org.example.service.LocationService;
import org.example.service.NotificationService;
import org.example.service.OrderService;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main
{
    public static void main(String[] args) {
        // Here AppConfig.class means giving metadata using JAVA Reflection API.
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Get all the beans present in IOC container i.e ApplicationContext interface which got implemented using AnnotationConfigApplicationContext class.
        OrderService orderService = context.getBean(OrderService.class); // Internally UPIPayment dependency will be inserted as UPIPayment has @primary annotation.
        DeliveryManager deliveryManager = context.getBean(DeliveryManager.class);
        System.out.println(orderService);
        System.out.println(deliveryManager);

        /* See when you use @Bean to create a bean, Spring will use the method name as the bean name. So here, the bean name is createUserClassBeanAndGiveItToIocContainerToStoreAndManageWhileReadingAppConfigClass. But if you want to give a custom name to your bean, you can use @Bean(name = "customName") annotation.
           Exception in thread "main" org.springframework.beans.factory.NoUniqueBeanDefinitionException: No qualifying bean of type 'org.example.User' available: expected single matching bean but found 2: createUserClassBeanAndGiveItToIocContainerToStoreAndManageWhileReadingAppConfigClass,userBeanCreatedBySwasthik
        User user = context.getBean(User.class);
        System.out.println(user); */

        User user1 = context.getBean("createUserClassBeanAndGiveItToIocContainerToStoreAndManageWhileReadingAppConfigClass", User.class);
        System.out.println(user1);

        User user2 = context.getBean("userBeanCreatedBySwasthik", User.class);
        System.out.println(user2);

        System.out.println("Bean name comparision --> " + (user1 == user2));

        PaymentService paymentService = context.getBean(PaymentService.class); // Spring finds two beans of type PaymentService. UPIPayment has @Primary. Spring selects UPIPayment.
        PaymentService paymentService1 = context.getBean("cardPayment", PaymentService.class); // Even though UPIPayment has @Primary! Why? Because you're explicitly requesting the bean by its name. @Primary doesn't override an explicit bean-name lookup.
        DeliveryService deliveryService = context.getBean(DeliveryService.class); // Spring finds two beans of type DeliveryService. AmazonDelivery has @Primary. Spring selects AmazonDelivery.
        DeliveryService deliveryService1 = context.getBean("postal_bean", DeliveryService.class);
        System.out.println(paymentService);
        System.out.println(paymentService1);
        System.out.println(deliveryService);
        System.out.println(deliveryService1);

        NotificationService notificationService = context.getBean(NotificationService.class);
        LocationService locationService = context.getBean(LocationService.class);
        System.out.println(notificationService);
        System.out.println(locationService);

        orderService.placeOrder();
        deliveryManager.showMessage();

        // Circular dependency
        OrderServiceCircular orderServiceCircular = context.getBean(OrderServiceCircular.class);
        PaymentServiceCircular paymentServiceCircular = context.getBean(PaymentServiceCircular.class);
        System.out.println(orderServiceCircular);
        System.out.println(paymentServiceCircular);

        // bean scopes
        // singleton
        UserService obj1 = context.getBean(UserService.class);
        UserService obj2 = context.getBean(UserService.class);
        System.out.println(obj1 == obj2);
        TestUserService testUserService = context.getBean(TestUserService.class);
        testUserService.test();

        // singleton confusion with @Bean
        BookService bookService1 = context.getBean("bookServiceBean1", BookService.class);
        BookService bookService2 = context.getBean("bookServiceBean2", BookService.class);
        System.out.println("BookService comparision");
        System.out.println(bookService1 == bookService2);

        // prototype
        ClientService obj3 = context.getBean(ClientService.class);
        ClientService obj4 = context.getBean(ClientService.class);
        System.out.println(obj3 == obj4);
        TestClientService testClientService = context.getBean(TestClientService.class);
        testClientService.test();

        FacilityService facilityService = context.getBean(FacilityService.class);
        facilityService.orderFacility(true);
        facilityService.orderFacility(false);
    }
}