package org.example.service;

import org.springframework.stereotype.Component;

@Component
public class NotificationService
{
    public void notifyUser(String message)
    {
        System.out.println(message);
    }
}