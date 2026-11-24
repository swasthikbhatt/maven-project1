package org.example;

import org.example.config.AppConfig;
import org.example.delivery.DeliveryService;
import org.example.payment.PaymentService;
import org.example.service.DeliveryManager;
import org.example.service.LocationService;
import org.example.service.NotificationService;
import org.example.service.OrderService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main
{
    public static void main(String[] args)
    {
        // Here AppConfig.class means giving metadata using JAVA Reflection API.
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Get all the beans present in IOC container i.e ApplicationContext interface which got implemented using AnnotationConfigApplicationContext class.
        OrderService orderService = context.getBean(OrderService.class); // Internally UPIPayment dependency will be inserted as UPIPayment has @primary annotation.
        DeliveryManager deliveryManager = context.getBean(DeliveryManager.class);
        System.out.println(orderService);
        System.out.println(deliveryManager);

        User user = context.getBean(User.class);
        System.out.println(user);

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
    }
}